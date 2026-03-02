import { useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../api/axiosConfig"; // or wherever your axios instance is

export default function Login() {
  const navigate = useNavigate();

  const [credentials, setCredentials] = useState({
    email: "",
    password: ""
  });

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      await api.post("/auth/login", credentials);

      // ✅ ADD THIS LINE HERE
      navigate("/verify-otp");

    } catch (error) {
      console.error("Login failed", error);
    }
  };

  return (
    <form onSubmit={handleSubmit}>
      <input
        type="email"
        placeholder="Email"
        onChange={(e) =>
          setCredentials({ ...credentials, email: e.target.value })
        }
      />

      <input
        type="password"
        placeholder="Password"
        onChange={(e) =>
          setCredentials({ ...credentials, password: e.target.value })
        }
      />

      <button type="submit">Login</button>
    </form>
  );
}