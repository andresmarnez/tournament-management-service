package com.andresmarnez.tournamentmanagementservice.security;

import com.andresmarnez.tournamentmanagementserviceapi.model.user.Role;
import com.andresmarnez.tournamentmanagementserviceapi.security.AuthenticationFilter;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.ws.rs.Priorities;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.ext.Provider;

import java.io.IOException;
import java.security.Principal;

@Provider
@Priority(Priorities.AUTHENTICATION)
public class TournamentAuthenticationFilter extends AuthenticationFilter {

    private final JwtService jwtService;

    @Inject
    public TournamentAuthenticationFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected boolean isValidToken(String token) {
        return jwtService.isValid(token);
    }

    @Override
    protected boolean hasRequiredRole(String token, Role[] requiredRoles) {
        if (requiredRoles == null || requiredRoles.length == 0) {
            return true;
        }
        String roleStr = jwtService.extractRole(token);
        for (Role required : requiredRoles) {
            if (required.name().equalsIgnoreCase(roleStr)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void filter(ContainerRequestContext requestContext) throws IOException {
        super.filter(requestContext);

        // If the request was not aborted, extract principal and set SecurityContext
        String authHeader = requestContext.getHeaderString("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            if (jwtService.isValid(token)) {
                String userId = jwtService.extractUserId(token);
                String role = jwtService.extractRole(token);
                requestContext.setSecurityContext(new JwtSecurityContext(userId, role));
            }
        }
    }

    private static class JwtSecurityContext implements jakarta.ws.rs.core.SecurityContext {
        private final String userId;
        private final String role;

        JwtSecurityContext(String userId, String role) {
            this.userId = userId;
            this.role = role;
        }

        @Override
        public Principal getUserPrincipal() {
            return () -> userId;
        }

        @Override
        public boolean isUserInRole(String r) {
            return role != null && role.equalsIgnoreCase(r);
        }

        @Override
        public boolean isSecure() {
            return false;
        }

        @Override
        public String getAuthenticationScheme() {
            return "Bearer";
        }
    }
}
