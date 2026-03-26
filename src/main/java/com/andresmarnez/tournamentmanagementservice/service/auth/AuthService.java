package com.andresmarnez.tournamentmanagementservice.service.auth;

import com.andresmarnez.tournamentmanagementservice.model.UserEntity;
import com.andresmarnez.tournamentmanagementservice.model.RefreshTokenEntity;
import com.andresmarnez.tournamentmanagementserviceapi.requests.auth.LoginRequest;
import com.andresmarnez.tournamentmanagementserviceapi.requests.auth.RefreshTokenRequest;
import com.andresmarnez.tournamentmanagementserviceapi.requests.auth.RegisterRequest;

public interface AuthService {

    UserEntity register(RegisterRequest request);

    record TokenPair(String accessToken, String refreshToken, long expiresIn) {}

    TokenPair login(LoginRequest request);

    TokenPair refresh(RefreshTokenRequest request);

    void logout(RefreshTokenRequest request);
}
