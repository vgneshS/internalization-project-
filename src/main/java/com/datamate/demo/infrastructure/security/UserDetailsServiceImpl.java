package com.datamate.demo.infrastructure.security;

import com.datamate.demo.domain.model.UserProfile;
import com.datamate.demo.domain.repository.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

/**
 * Implementation of Spring Security UserDetailsService.
 * Fetches user credentials from the database.
 */
@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserProfileRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserProfile user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("error.user.not.found" + username));

        return new User(
                user.getUsername(),
                user.getPassword(),
                Collections.emptyList() // No roles for this demo
        );
    }
}
