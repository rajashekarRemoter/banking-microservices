package com.quickinvoice.userservice.controller;

import com.quickinvoice.userservice.entity.User;
import com.quickinvoice.userservice.repository.UserRepository;
import com.quickinvoice.userservice.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import com.quickinvoice.userservice.dto.LoginRequest;
import com.quickinvoice.userservice.dto.OtpRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import java.util.Random;
import java.util.UUID;
import java.time.LocalDateTime;
import java.util.Map;
import org.springframework.http.HttpStatus;
import com.quickinvoice.userservice.entity.OtpToken;
import com.quickinvoice.userservice.entity.RefreshToken;
import com.quickinvoice.userservice.repository.OtpRepository;
import com.quickinvoice.userservice.repository.RefreshTokenRepository;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;
    private final OtpRepository otpRepository;
    private final RefreshTokenRepository refreshTokenRepository;

    @PostMapping("/register")
    public User register(@RequestBody User user){
        user.setPassword(encoder.encode(user.getPassword()));
        return repo.save(user);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        String otp = String.valueOf(new Random().nextInt(900000) + 100000);

        OtpToken otpToken = new OtpToken();
        otpToken.setUsername(request.getUsername());
        otpToken.setOtp(otp);
        otpToken.setExpiryTime(LocalDateTime.now().plusMinutes(5));

        otpRepository.save(otpToken);

        System.out.println("OTP: " + otp);

        return ResponseEntity.ok("OTP sent");
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<?> verifyOtp(@RequestBody OtpRequest request) {

        OtpToken otpToken = otpRepository
                .findByUsername(request.getUsername())
                .orElseThrow();

        if (!otpToken.getOtp().equals(request.getOtp())
                || otpToken.getExpiryTime().isBefore(LocalDateTime.now())) {

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        String accessToken = jwtUtil.generateToken(request.getUsername());

        String refreshToken = UUID.randomUUID().toString();

        RefreshToken rt = new RefreshToken();
        rt.setUsername(request.getUsername());
        rt.setToken(refreshToken);
        rt.setExpiryDate(LocalDateTime.now().plusDays(7));

        refreshTokenRepository.save(rt);

        return ResponseEntity.ok(
                Map.of("accessToken", accessToken,
                        "refreshToken", refreshToken)
        );
    }
}