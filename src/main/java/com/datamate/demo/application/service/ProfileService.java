package com.datamate.demo.application.service;

import com.datamate.bedrock.framework.common.exception.exceptions.BusinessException;
import com.datamate.bedrock.framework.common.i18n.spring.service.FormatterService;
import com.datamate.bedrock.framework.common.i18n.vo.BedrockMonetaryAmount;
import com.datamate.bedrock.framework.common.i18n.vo.BedrockPhoneNumber;
import com.datamate.bedrock.framework.common.i18n.vo.BedrockQuantity;
import com.datamate.demo.domain.model.UserProfile;
import com.datamate.demo.domain.repository.UserProfileRepository;
import com.datamate.demo.presentation.dto.UserProfileDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Application Service for User Profile.
 */
@Service
@RequiredArgsConstructor
public class ProfileService {

    private final UserProfileRepository repository;
    private final FormatterService formatterService;
    private final MessageSource messageSource;
    private final com.datamate.demo.domain.service.DataTranslationService dataTranslationService;

    public UserProfileDTO getProfile(String username) {
        UserProfile profile = repository.findByUsername(username)
                .orElseThrow(() -> new BusinessException("error.user.not.found"));

        Locale currentLocale = LocaleContextHolder.getLocale();

        return UserProfileDTO.builder()
                .username(profile.getUsername())
                .firstName(dataTranslationService.translate("UserProfile", "firstName", profile.getFirstName(), currentLocale))
                .lastName(dataTranslationService.translate("UserProfile", "lastName", profile.getLastName(), currentLocale))
                .email(profile.getEmail())
                .dateOfBirth(profile.getDateOfBirth())
                .phoneNumber(profile.getPhoneNumber())
                .walletBalance(profile.getWalletBalance())
                .weightKg(profile.getWeightKg())
                .preferredLocale(profile.getPreferredLocale())
                // Localized Strings using Bedrock Framework (with Null Safety)
                .formattedDateOfBirth(profile.getDateOfBirth() != null ? formatterService.formatDate(profile.getDateOfBirth(), null, currentLocale) : null)
                .formattedPhoneNumber(formatPhone(profile.getPhoneNumber(), currentLocale))
                .formattedWalletBalance(profile.getWalletBalance() != null ? formatterService.formatMonetaryAmount(new BedrockMonetaryAmount(profile.getWalletBalance(), "USD"), null, currentLocale) : null)
                .formattedWeight(profile.getWeightKg() != null ? formatWeight(profile.getWeightKg(), currentLocale) : null)
                // Add UI Labels
                .labels(getLocalizedLabels(currentLocale))
                .build();
    }

    public void savePreference(String username, String lang) {
        UserProfile profile = repository.findByUsername(username)
                .orElseThrow(() -> new BusinessException("error.user.not.found"));
        profile.setPreferredLocale(lang);
        repository.save(profile);
    }

    public void updateProfile(String username, UserProfileDTO updateDto) {
        UserProfile profile = repository.findByUsername(username)
                .orElseThrow(() -> new BusinessException("error.user.not.found"));
        
        // Only update fields if they are provided (Not Null)
        if (updateDto.getFirstName() != null) profile.setFirstName(updateDto.getFirstName());
        if (updateDto.getLastName() != null) profile.setLastName(updateDto.getLastName());
        if (updateDto.getEmail() != null) profile.setEmail(updateDto.getEmail());
        if (updateDto.getDateOfBirth() != null) profile.setDateOfBirth(updateDto.getDateOfBirth());
        if (updateDto.getPhoneNumber() != null) profile.setPhoneNumber(updateDto.getPhoneNumber());
        if (updateDto.getWalletBalance() != null) profile.setWalletBalance(updateDto.getWalletBalance());
        if (updateDto.getWeightKg() != null) profile.setWeightKg(updateDto.getWeightKg());
        if (updateDto.getPreferredLocale() != null) profile.setPreferredLocale(updateDto.getPreferredLocale());
        
        repository.save(profile);
    }

    private String formatPhone(String phone, Locale locale) {
        if (phone == null || phone.isEmpty()) return null;
        try {
            return formatterService.formatPhoneNumber(new BedrockPhoneNumber(1, Long.parseLong(phone.replaceAll("[^0-9]", ""))), null, locale);
        } catch (Exception e) {
            return phone; // Fallback to raw if parsing fails
        }
    }

    private Map<String, String> getLocalizedLabels(Locale locale) {
        Map<String, String> labels = new HashMap<>();
        labels.put("firstName", messageSource.getMessage("profile.label.name", null, locale));
        labels.put("lastName", messageSource.getMessage("profile.label.lastName", null, locale));
        labels.put("email", messageSource.getMessage("profile.label.email", null, locale));
        labels.put("dateOfBirth", messageSource.getMessage("profile.label.dob", null, locale));
        labels.put("wallet", messageSource.getMessage("profile.label.wallet", null, locale));
        labels.put("weight", messageSource.getMessage("profile.label.weight", null, locale));
        return labels;
    }

    private String formatWeight(Double weightKg, Locale locale) {
        BedrockQuantity quantity = new BedrockQuantity(weightKg, "kg");
        return formatterService.formatQuantity(quantity, null, locale);
    }
}
