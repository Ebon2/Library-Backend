package com.rojas.library.shopping.application.port.out;

import com.rojas.library.shopping.domain.ShoppingCart;
import org.jetbrains.annotations.Unmodifiable;
import org.jspecify.annotations.NonNull;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CartRepository {
    void update(ShoppingCart car);

    boolean hasShoppingCartByUserId(UUID userId);

    Optional<ShoppingCart> getCartByUserId(UUID currentUserId);

    @NonNull
    @Unmodifiable List<UUID> getUserIdsByBookId(UUID bookId);

    void create(ShoppingCart car);

    void removeBook(UUID bookId);
}
