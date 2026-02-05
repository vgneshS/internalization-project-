package com.datamate.demo.presentation.controller;

import com.datamate.demo.application.service.ProfileService;
import com.datamate.demo.presentation.dto.UserProfileDTO;
import com.datamate.bedrock.framework.common.security.vo.UserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for User Profile.
 */
@RestController
@RequestMapping("/api/v1/profiles")
@RequiredArgsConstructor
public class UserProfileController {

    private final ProfileService profileService;

    @GetMapping("/me")
    @PreAuthorize("isAuthenticated()")
    public UserProfileDTO getMyProfile(@AuthenticationPrincipal UserDetails userDetails) {
        return profileService.getProfile(userDetails.username());
    }

    @PostMapping("/me/preference")
    public void updatePreference(@AuthenticationPrincipal UserDetails userDetails, @RequestParam String lang) {
        profileService.savePreference(userDetails.username(), lang);
    }

    @PutMapping("/me")
    @PreAuthorize("isAuthenticated()")
    public void updateMyProfile(@AuthenticationPrincipal UserDetails userDetails, @RequestBody UserProfileDTO updateDto) {
        profileService.updateProfile(userDetails.username(), updateDto);
    }

    @GetMapping("/{username}")
    @PreAuthorize("isAuthenticated()")
    public UserProfileDTO getProfileByUsername(@PathVariable String username) {
        return profileService.getProfile(username);
    }
}
