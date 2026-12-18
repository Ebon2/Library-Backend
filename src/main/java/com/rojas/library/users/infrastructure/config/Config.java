package com.rojas.library.users.infrastructure.config;

import com.rojas.library.shared.infrastructure.security.CustomUserDetails;
import com.rojas.library.users.application.port.out.CurrentUserProvider;
import com.rojas.library.users.domain.User;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Configuration
public class Config {

    @Bean
    public CurrentUserProvider currentUserProvider() {
        return () -> {
            Authentication authentication = SecurityContextHolder
                    .getContext()
                    .getAuthentication();

            if (authentication == null
                    || !authentication.isAuthenticated()
                    || authentication instanceof AnonymousAuthenticationToken
                    || !(authentication.getPrincipal() instanceof CustomUserDetails user)) {
                throw new RuntimeException("Authentication required");
            }

            //noinspection SuspiciousMethodCalls
            return new User(
                    user.getId(),
                    user.getUsername(),
                    user.getEmail(),
                    user.getPassword(),
                    user.getAuthorities().contains("ADMIN")
            );
        };
    }
}
