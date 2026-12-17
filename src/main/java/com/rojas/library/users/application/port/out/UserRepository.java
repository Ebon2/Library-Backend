package com.rojas.library.users.application.port.out;

import com.rojas.library.users.domain.User;
import lombok.NonNull;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository {
    Optional<User> findByEmail(@NonNull String email);

    Optional<User> findByName(@NonNull String name);

    Optional<User> findById(@NonNull UUID id);

    boolean existsByEmail(@NonNull String email);

    boolean existsByUsername(@NonNull String username);
    boolean existsById(@NonNull UUID id);

    boolean isAdmin(@NonNull UUID id);

    void saveUser(@NonNull User user);

    void updateUser(@NonNull User user);

    List<User> getAll();

    void deleteUser(@NonNull UUID id);
}
