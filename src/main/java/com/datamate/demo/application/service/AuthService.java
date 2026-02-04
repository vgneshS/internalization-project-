package com.datamate.demo.application.service;

import com.datamate.bedrock.framework.common.exception.exceptions.BusinessException;
import com.datamate.bedrock.framework.common.security.jwt.service.JwtTokenService;
import com.datamate.demo.presentation.dto.AuthResponse;
import com.datamate.demo.presentation.dto.LoginRequest;
import com.datamate.bedrock.framework.common.security.vo.UserDetails;
import com.datamate.demo.domain.model.UserProfile;
import com.datamate.demo.domain.repository.UserProfileRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

/**
 * Application Service for authentication logic.
 */
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserProfileRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenService jwtTokenService;

    /**
     * Authenticates a user and generates a JWT token.
     * 
     * @param request the login request containing username and password
     * @return AuthResponse containing the JWT token
     * @throws BusinessException if authentication fails
     */
    public AuthResponse login(LoginRequest request) {
        UserProfile user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new BusinessException("error.user.not.found"));

        if (passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            // Map our domain entity to Bedrock's security VO
            UserDetails bedrockUser = UserDetails.of(
                user.getId().toString(),
                user.getUsername(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName()
            );

            String token = jwtTokenService.generateAccessToken(bedrockUser);
            return new AuthResponse(token);
        }

        throw new BusinessException("error.unauthorized");
    }
}
