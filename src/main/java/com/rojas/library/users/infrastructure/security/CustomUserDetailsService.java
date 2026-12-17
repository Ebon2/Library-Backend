package com.rojas.library.users.infrastructure.security;

import com.rojas.library.shared.infrastructure.security.CustomUserDetails;
import com.rojas.library.users.application.port.out.UserRepository;
import com.rojas.library.users.domain.User;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;

    @Override
    @NonNull
    public UserDetails loadUserByUsername(@NonNull String username) throws UsernameNotFoundException {
        // Busca en tu BD usando tu repositorio
        User user = userRepository.findByName(username) // O findByUserName según tu lógica
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));

        // Transforma tu modelo de Dominio a un UserDetails de Spring Security
        return new CustomUserDetails(
                user.getId(),
                user.getUserName(),
                user.getEmail(),
                user.getPw(),
                List.of(new SimpleGrantedAuthority(user.isAdmin() ? "ROLE_ADMIN" : "ROLE_USER"))
        );
    }
}
