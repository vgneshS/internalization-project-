package com.datamate.demo.infrastructure.persistence;

import com.datamate.demo.domain.model.UserProfile;
import com.datamate.demo.domain.repository.UserProfileRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Spring Data JPA Repository interface.
 */
interface SpringDataUserProfileRepository extends JpaRepository<UserProfile, Long> {
    Optional<UserProfile> findByUsername(String username);
}

/**
 * Infrastructure implementation of the Domain Repository.
 */
@Repository
public class JpaUserProfileRepository implements UserProfileRepository {

    private final SpringDataUserProfileRepository repository;

    public JpaUserProfileRepository(SpringDataUserProfileRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<UserProfile> findByUsername(String username) {
        return repository.findByUsername(username);
    }

    @Override
    public UserProfile save(UserProfile userProfile) {
        return repository.save(userProfile);
    }
}
