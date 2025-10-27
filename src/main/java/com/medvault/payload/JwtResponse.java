package com.medvault.payload;

public class JwtResponse {
    private String token;
    private String type = "Bearer";
    private Long id;
    private String username;
    private String email;
    private java.util.List<String> roles;

    public JwtResponse(String accessToken, Long id, String username, String email, java.util.List<String> roles) {
        this.token = accessToken;
        this.id = id;
        this.username = username;
        this.email = email;
        this.roles = roles;
    }

    // Getters and setters
}
