package com.ptech.gemp.dto;

public class TokenCheckRequest {
    private String token;

    public TokenCheckRequest() {
    }

    public TokenCheckRequest(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
