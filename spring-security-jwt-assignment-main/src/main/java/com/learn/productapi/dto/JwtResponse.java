package com.learn.productapi.dto;
import lombok.*;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class JwtResponse {
    private String token;
    private String refreshToken;
    public JwtResponse(String token) {
        this.token = token;
    }
}
