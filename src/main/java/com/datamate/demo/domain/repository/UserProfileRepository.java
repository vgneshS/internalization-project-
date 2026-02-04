package com.datamate.demo.domain.repository;

import com.datamate.demo.domain.model.UserProfile;
import java.util.Optional;

/**
 * Domain Repository Interface for User Profile.
 */
public interface UserProfileRepository {
    Optional<UserProfile> findByUsername(String username);
    UserProfile save(UserProfile userProfile);
}
