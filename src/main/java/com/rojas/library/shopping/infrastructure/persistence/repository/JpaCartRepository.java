package com.rojas.library.shopping.infrastructure.persistence.repository;

import com.rojas.library.shopping.infrastructure.persistence.entity.CartItemEntity;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface JpaCartRepository extends JpaRepository<CartItemEntity, CartItemEntity.CartItemId> {

    List<CartItemEntity> findAllById_UserId(UUID userId);


    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("DELETE FROM CartItemEntity c WHERE c.id.userId = :userId")
    void deleteAllById_UserId(@Param("userId") @NonNull UUID userId);


    boolean existsById_UserId(UUID userId);

    @Query("SELECT DISTINCT c.id.userId FROM CartItemEntity c WHERE c.id.bookId = :bookId")
    List<UUID> findUserIdsByBookId(@Param("bookId") UUID bookId);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("DELETE FROM CartItemEntity c WHERE c.id.bookId = :bookId")
    void deleteAllById_BookId(@Param("bookId") UUID bookId);
}