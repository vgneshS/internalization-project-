package com.datamate.demo.presentation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO for authentication responses.
 */
@Data
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private String type = "Bearer";

    public AuthResponse(String token) {
        this.token = token;
    }
}
