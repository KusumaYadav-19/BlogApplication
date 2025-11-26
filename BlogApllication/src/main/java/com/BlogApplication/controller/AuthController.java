package com.BlogApplication.controller;

import com.BlogApplication.DTO.JwtResponse;
import com.BlogApplication.DTO.LoginDto;
import com.BlogApplication.payload.ResponseBuilder;
import com.BlogApplication.service.AuthenticationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthenticationService authenticationService;

    public AuthController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginDto loginDto) {
        try {
            JwtResponse jwtResponse = authenticationService.login(loginDto);
            return ResponseBuilder.success(
                    jwtResponse,
                    jwtResponse.getMessage()
            );
        } catch (RuntimeException e) {
            return ResponseBuilder.error(
                    e.getMessage(),
                    HttpStatus.UNAUTHORIZED
            );
        } catch (Exception e) {
            return ResponseBuilder.error(
                    "Something went wrong during login: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }
}

