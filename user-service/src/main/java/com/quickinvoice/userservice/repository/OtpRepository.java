package com.quickinvoice.userservice.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.quickinvoice.userservice.entity.OtpToken;


public interface OtpRepository extends JpaRepository<OtpToken, Long> {
    Optional<OtpToken> findByUsername(String username);
}