package com.ptech.gemp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TokenCheckResponse {
    private boolean valid;
    private boolean expired;
    private String message;
    private Integer userId;
    private String username;
    private String role;

    public TokenCheckResponse(boolean valid, boolean expired, String message) {
        this.valid = valid;
        this.expired = expired;
        this.message = message;
    }
}
