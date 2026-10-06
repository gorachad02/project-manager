package org.team.projectmanager.common;

import static org.team.projectmanager.common.Verifier.nullCheck;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;

@Component
public class UserContext {

    public @Nullable String getCurrentUserEmail() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof Jwt jwt)
            return jwt.getClaimAsString("email");
        throw new IllegalStateException("No valid JWT authentication found in security context");
    }

    public boolean isManager(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        nullCheck("User not authenticated", auth);
        return auth.getAuthorities().stream()
                   .anyMatch(a -> "ROLE_MANAGER".equals(a.getAuthority()));
    }

}
