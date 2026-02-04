package com.datamate.demo.presentation.dto;

import lombok.Data;

/**
 * DTO for login requests.
 */
@Data
public class LoginRequest {
    private String username;
    private String password;
}
