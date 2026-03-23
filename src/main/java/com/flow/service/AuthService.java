package com.flow.service;

import com.flow.dto.AuthResponse;
import com.flow.dto.LoginRequest;
import com.flow.dto.RegisterRequest;
import com.flow.model.User;
import com.flow.repository.UserRepository;
import com.flow.security.JwtUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public AuthService(UserRepository userRepository, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
    }

    public AuthResponse register(RegisterRequest req) {
        if (req.getEmail() == null || req.getEmail().isBlank())
            return AuthResponse.error("Email is required");

        if (req.getPassword() == null || req.getPassword().length() < 6)
            return AuthResponse.error("Password must be at least 6 characters");

        if (userRepository.existsByEmail(req.getEmail().toLowerCase()))
            return AuthResponse.error("An account with this email already exists");

        User user = new User();
        user.setEmail(req.getEmail().toLowerCase().trim());
        user.setPassword(encoder.encode(req.getPassword()));
        user.setFirstName(req.getFirstName());
        user.setLastName(req.getLastName());
        user.setPhone(req.getPhone());
        user.setBusinessName(req.getBusinessName());
        user.setBusinessType(req.getBusinessType());

        User saved = userRepository.save(user);
        String token = jwtUtil.generateToken(saved.getId(), saved.getEmail());

        return AuthResponse.ok(token, saved.getFirstName(), saved.getLastName(),
                               saved.getEmail(), saved.getBusinessName());
    }

    public AuthResponse login(LoginRequest req) {
        if (req.getEmail() == null || req.getPassword() == null)
            return AuthResponse.error("Email and password are required");

        Optional<User> opt = userRepository.findByEmail(req.getEmail().toLowerCase().trim());
        if (opt.isEmpty())
            return AuthResponse.error("No account found with this email");

        User user = opt.get();
        if (!encoder.matches(req.getPassword(), user.getPassword()))
            return AuthResponse.error("Incorrect password");

        String token = jwtUtil.generateToken(user.getId(), user.getEmail());
        return AuthResponse.ok(token, user.getFirstName(), user.getLastName(),
                               user.getEmail(), user.getBusinessName());
    }
}