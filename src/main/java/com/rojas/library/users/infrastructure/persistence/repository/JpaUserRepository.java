package com.rojas.library.users.infrastructure.persistence.repository;

import com.rojas.library.users.infrastructure.persistence.entity.UserEntity;
import lombok.NonNull;
import org.jspecify.annotations.NullMarked;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
@NullMarked
public interface JpaUserRepository extends JpaRepository<UserEntity, UUID> {
    Optional<UserEntity> findByUserName(String userName);
    boolean existsByEmail(String email);

    boolean existsByUserName(String userName);

    boolean existsByIdAndIsAdminTrue(@NonNull UUID id);
}
