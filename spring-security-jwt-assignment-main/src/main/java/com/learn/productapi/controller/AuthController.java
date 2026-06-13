package com.learn.productapi.controller;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.authentication.*;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

import com.learn.productapi.dto.*;
import com.learn.productapi.exception.InvalidTokenException;
import com.learn.productapi.security.JwtUtil;
@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "Login and token refresh APIs")
public class AuthController {
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtUtil jwtUtil;
    @PostMapping("/login")
    @Operation(summary = "Login and receive JWT token")
    public ResponseEntity<JwtResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        try {
            authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    loginRequest.getUsername(),
                    loginRequest.getPassword()
                )
            );
        } catch (AuthenticationException ex) {
            return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(new JwtResponse("Invalid username or password"));
        }
        String accessToken  = jwtUtil.generateToken(loginRequest.getUsername());
        String refreshToken = jwtUtil.generateRefreshToken(loginRequest.getUsername());
        return ResponseEntity.ok(new JwtResponse(accessToken, refreshToken));
    }
    @PostMapping("/refresh")
    @Operation(summary = "Get new access token using refresh token")
    public ResponseEntity<JwtResponse> refreshToken(
            @Valid @RequestBody RefreshTokenRequest request) {
        String refreshToken = request.getRefreshToken();
        if (!jwtUtil.validateToken(refreshToken)) {
            throw new InvalidTokenException("Invalid or Expired Refresh Token");
        }
        String username    = jwtUtil.extractUsername(refreshToken);
        String newAccess   = jwtUtil.generateToken(username);
        String newRefresh  = jwtUtil.generateRefreshToken(username);
        return ResponseEntity.ok(new JwtResponse(newAccess, newRefresh));
    }
}
