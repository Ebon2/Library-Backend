package com.rojas.library.users.application.port.out;

import com.rojas.library.users.domain.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository {
    Optional<User> findByEmail(String email);

    Optional<User> findByName(String name);

    Optional<User> findById(UUID id);

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);
    boolean existsById(UUID id);

    boolean isAdmin(UUID id);

    void saveUser(User user);

    void updateUser(User user);

    List<User> getAll();

    void deleteUser(UUID id);
}
