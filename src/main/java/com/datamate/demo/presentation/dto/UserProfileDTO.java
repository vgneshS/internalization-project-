package com.datamate.demo.presentation.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;
import java.util.Map;

/**
 * Data Transfer Object for User Profile.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserProfileDTO {

    @NotBlank(message = "{error.username.required}")
    private String username;

    @NotBlank(message = "{error.name.required}")
    private String firstName;

    private String lastName;

    @Email(message = "{error.email.invalid}")
    private String email;

    private LocalDate dateOfBirth;
    
    // Raw numeric/string values for updates
    private String phoneNumber;
    private java.math.BigDecimal walletBalance;
    private Double weightKg;
    
    // Formatted fields for i18n demo
    private String formattedDateOfBirth;
    private String formattedPhoneNumber;
    private String formattedWalletBalance;
    private String formattedWeight;
    
    private String preferredLocale;
    private Map<String, String> labels;
}
