package com.rojas.library.users.infrastructure.persistence.repository;

import com.rojas.library.users.application.port.out.UserRepository;
import com.rojas.library.users.domain.User;
import com.rojas.library.users.infrastructure.persistence.entity.UserEntity;
import org.apache.commons.lang3.NotImplementedException;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class UserRepositoryImpl implements UserRepository {
    private final JpaUserRepository jpaUserRepository;

    public UserRepositoryImpl(final JpaUserRepository jpaUserRepository) {
        this.jpaUserRepository = jpaUserRepository;
    }

    @Override
    public Optional<User> findByEmail(String email) {
        //TODO
        throw new NotImplementedException();
    }

    @Override
    public Optional<User> findByName(String name) {
        return jpaUserRepository.findByUserName(name).map(this::entityToUser);
    }

    @Override
    public Optional<User> findById(UUID id) {
        return jpaUserRepository.findById(id).map(this::entityToUser);
    }

    @Override
    public boolean existsByEmail(String email) {
        return jpaUserRepository.existsByEmail(email);
    }

    @Override
    public boolean existsByUsername(String userName) {
        return jpaUserRepository.existsByUserName(userName);
    }

    @Override
    public boolean existsById(UUID id) {
        return jpaUserRepository.existsById(id);
    }

    @Override
    public boolean isAdmin(UUID id) {
        return jpaUserRepository.existsByIdAndIsAdminTrue(id);
    }

    @Override
    public void saveUser(User user) {
        jpaUserRepository.save(userToEntity(user));
    }

    @Override
    public void updateUser(User user) {
        this.saveUser(user);
    }

    @Override
    public List<User> getAll() {
        return jpaUserRepository.findAll().stream().map(this::entityToUser).toList();
    }

    @Override
    public void deleteUser(UUID id) {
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
