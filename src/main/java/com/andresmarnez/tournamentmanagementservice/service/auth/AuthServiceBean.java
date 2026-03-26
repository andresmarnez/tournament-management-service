package com.andresmarnez.tournamentmanagementservice.service.auth;

import com.andresmarnez.tournamentmanagementservice.exception.service.BadRequestServiceException;
import com.andresmarnez.tournamentmanagementservice.exception.service.NotFoundServiceException;
import com.andresmarnez.tournamentmanagementservice.model.RefreshTokenEntity;
import com.andresmarnez.tournamentmanagementservice.model.UserEntity;
import com.andresmarnez.tournamentmanagementservice.repository.RefreshTokenRepository;
import com.andresmarnez.tournamentmanagementservice.repository.UserRepository;
import com.andresmarnez.tournamentmanagementservice.security.JwtService;
import com.andresmarnez.tournamentmanagementserviceapi.requests.auth.LoginRequest;
import com.andresmarnez.tournamentmanagementserviceapi.requests.auth.RefreshTokenRequest;
import com.andresmarnez.tournamentmanagementserviceapi.requests.auth.RegisterRequest;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
public class AuthServiceBean implements AuthService {

    private final UserRepository userRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final JwtService jwtService;
    private final BCryptPasswordEncoder passwordEncoder;

    @Inject
    public AuthServiceBean(UserRepository userRepository,
                           RefreshTokenRepository refreshTokenRepository,
                           JwtService jwtService) {
        this.userRepository = userRepository;
        this.refreshTokenRepository = refreshTokenRepository;
        this.jwtService = jwtService;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    @Override
    @Transactional
    public UserEntity register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new BadRequestServiceException("Username already taken: " + request.getUsername());
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestServiceException("Email already registered: " + request.getEmail());
        }

        UserEntity user = new UserEntity();
        user.uuid = UUID.randomUUID().toString();
        user.username = request.getUsername();
        user.email = request.getEmail();
        user.passwordHash = passwordEncoder.encode(request.getPassword());
        user.displayName = request.getDisplayName();
        user.role = "PLAYER";
        user.createdAt = Instant.now();

        return userRepository.save(user);
    }

    @Override
    @Transactional
    public TokenPair login(LoginRequest request) {
        UserEntity user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new BadRequestServiceException("Invalid credentials"));

        if (!passwordEncoder.matches(request.getPassword(), user.passwordHash)) {
            throw new BadRequestServiceException("Invalid credentials");
        }

        String accessToken = jwtService.generateAccessToken(user.uuid, user.username, user.role);
        String rawRefreshToken = jwtService.generateRefreshToken(user.uuid);

        RefreshTokenEntity refreshToken = new RefreshTokenEntity();
        refreshToken.uuid = UUID.randomUUID().toString();
        refreshToken.token = rawRefreshToken;
        refreshToken.userId = user.uuid;
        refreshToken.expiresAt = Instant.now().plusSeconds(jwtService.getRefreshTokenTtlSeconds());
        refreshToken.revoked = false;
        refreshTokenRepository.save(refreshToken);

        return new TokenPair(accessToken, rawRefreshToken, 900);
    }

    @Override
    @Transactional
    public TokenPair refresh(RefreshTokenRequest request) {
        RefreshTokenEntity stored = refreshTokenRepository.findByToken(request.getRefreshToken())
                .orElseThrow(() -> new BadRequestServiceException("Invalid refresh token"));

        if (stored.revoked || stored.expiresAt.isBefore(Instant.now())) {
            throw new BadRequestServiceException("Refresh token is expired or revoked");
        }

        UserEntity user = userRepository.findById(stored.userId)
                .orElseThrow(() -> new NotFoundServiceException("User not found"));

        stored.revoked = true;
        refreshTokenRepository.save(stored);

        String accessToken = jwtService.generateAccessToken(user.uuid, user.username, user.role);
        String newRefreshToken = jwtService.generateRefreshToken(user.uuid);

        RefreshTokenEntity newStored = new RefreshTokenEntity();
        newStored.uuid = UUID.randomUUID().toString();
        newStored.token = newRefreshToken;
        newStored.userId = user.uuid;
        newStored.expiresAt = Instant.now().plusSeconds(jwtService.getRefreshTokenTtlSeconds());
        newStored.revoked = false;
        refreshTokenRepository.save(newStored);

        return new TokenPair(accessToken, newRefreshToken, 900);
    }

    @Override
    @Transactional
    public void logout(RefreshTokenRequest request) {
        refreshTokenRepository.findByToken(request.getRefreshToken())
                .ifPresent(token -> {
                    token.revoked = true;
                    refreshTokenRepository.save(token);
                });
    }
}
