package com.andresmarnez.tournamentmanagementservice.controller.v1.auth;

import com.andresmarnez.tournamentmanagementservice.mappers.UserMapper;
import com.andresmarnez.tournamentmanagementservice.service.auth.AuthService;
import com.andresmarnez.tournamentmanagementserviceapi.contract.AuthResource;
import com.andresmarnez.tournamentmanagementserviceapi.exception.AuthResourceException;
import com.andresmarnez.tournamentmanagementserviceapi.exception.ErrorType;
import com.andresmarnez.tournamentmanagementserviceapi.model.user.User;
import com.andresmarnez.tournamentmanagementserviceapi.model.auth.TokenPair;
import com.andresmarnez.tournamentmanagementserviceapi.requests.auth.LoginRequest;
import com.andresmarnez.tournamentmanagementserviceapi.requests.auth.RefreshTokenRequest;
import com.andresmarnez.tournamentmanagementserviceapi.requests.auth.RegisterRequest;
import jakarta.inject.Inject;
import jakarta.ws.rs.Path;
import org.springframework.stereotype.Controller;

@Controller
@Path("/auth")
public class AuthController implements AuthResource {

    private final AuthService authService;
    private final UserMapper userMapper;

    @Inject
    public AuthController(AuthService authService, UserMapper userMapper) {
        this.authService = authService;
        this.userMapper = userMapper;
    }

    @Override
    public User register(RegisterRequest request) throws AuthResourceException {
        try {
            return userMapper.entityToApi(authService.register(request));
        } catch (IllegalArgumentException e) {
            throw new AuthResourceException(e, ErrorType.VALIDATION_ERROR);
        } catch (Exception e) {
            throw new AuthResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }

    @Override
    public TokenPair login(LoginRequest request) throws AuthResourceException {
        try {
            AuthService.TokenPair pair = authService.login(request);
            return new TokenPair(pair.accessToken(), pair.refreshToken(), pair.expiresIn());
        } catch (Exception e) {
            throw new AuthResourceException(e, ErrorType.VALIDATION_ERROR);
        }
    }

    @Override
    public TokenPair refresh(RefreshTokenRequest request) throws AuthResourceException {
        try {
            AuthService.TokenPair pair = authService.refresh(request);
            return new TokenPair(pair.accessToken(), pair.refreshToken(), pair.expiresIn());
        } catch (Exception e) {
            throw new AuthResourceException(e, ErrorType.VALIDATION_ERROR);
        }
    }

    @Override
    public void logout(RefreshTokenRequest request) throws AuthResourceException {
        try {
            authService.logout(request);
        } catch (Exception e) {
            throw new AuthResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }
}
