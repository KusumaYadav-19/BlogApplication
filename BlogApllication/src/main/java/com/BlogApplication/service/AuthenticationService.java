package com.BlogApplication.service;

import com.BlogApplication.DTO.JwtResponse;
import com.BlogApplication.DTO.LoginDto;
import com.BlogApplication.Repo.UserRepo;
import com.BlogApplication.entities.Users;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthenticationService(UserRepo userRepo, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public JwtResponse login(LoginDto loginDto) {
        Users user = userRepo.findByEmail(loginDto.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (!passwordEncoder.matches(loginDto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        String token = jwtService.generateToken(user.getId(), user.getEmail());

        return new JwtResponse(
                token,
                "Bearer",
                user.getId(),
                user.getEmail(),
                "Login successful"
        );
    }
}

