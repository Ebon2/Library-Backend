package com.rojas.library.users.infrastructure.persistence.repository;

import com.rojas.library.users.application.port.out.UserRepository;
import com.rojas.library.users.domain.User;
import com.rojas.library.users.infrastructure.persistence.entity.UserEntity;
import lombok.AllArgsConstructor;
import lombok.NonNull;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@AllArgsConstructor
public class UserRepositoryImpl implements UserRepository {
    private final JpaUserRepository jpaUserRepository;

    @Override
    public Optional<User> findByEmail(@NonNull String email) {
        return Optional.empty();
    }

    @Override
    public Optional<User> findByName(@NonNull String name) {
        return jpaUserRepository.findByUserName(name).map(this::entityToUser);
    }

    @Override
    public Optional<User> findById(@NonNull UUID id) {
        return jpaUserRepository.findById(id).map(this::entityToUser);
    }

    @Override
    public boolean existsByEmail(@NonNull String email) {
        return jpaUserRepository.existsByEmail(email);
    }

    @Override
    public boolean existsByUsername(@NonNull String userName) {
        return jpaUserRepository.existsByUserName(userName);
    }

    @Override
    public boolean existsById(@NonNull UUID id) {
        return jpaUserRepository.existsById(id);
    }

    @Override
    public boolean isAdmin(@NonNull UUID id) {
        return jpaUserRepository.existsByIdAndIsAdminTrue(id);
    }

    @Override
    public void saveUser(@NonNull User user) {
        jpaUserRepository.save(userToEntity(user));
    }

    @Override
    public void updateUser(@NonNull User user) {
        this.saveUser(user);
    }

    @Override
    public List<User> getAll() {
        return jpaUserRepository.findAll().stream().map(this::entityToUser).toList();
    }

    @Override
    public void deleteUser(@NonNull UUID id) {
        jpaUserRepository.deleteById(id);
    }

    private User entityToUser(UserEntity userEntity) {
        return new User(
                userEntity.getId(),
                userEntity.getUserName(),
                userEntity.getEmail(),
                userEntity.getPassword(),
                userEntity.isAdmin()
        );
    }

    private UserEntity userToEntity(User user) {
        return new UserEntity(
                user.getId(),
                user.getUserName(),
                user.getEmail(),
                user.getPw(),
                user.isAdmin()
        );
    }
}
