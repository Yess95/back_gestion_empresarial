package com.ptech.gemp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JwtAuthResponse {
    private String accessToken;
    private String refreshToken;
    private Long expiresIn;
    private String tokenType = "Bearer";
    private Integer userId;
    private String username;
    private String role;

    public JwtAuthResponse(String accessToken, String refreshToken, Long expiresIn, Integer userId, String username, String role) {
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.expiresIn = expiresIn;
        this.tokenType = "Bearer";
        this.userId = userId;
        this.username = username;
        this.role = role;
    }
}
