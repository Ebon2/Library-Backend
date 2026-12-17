package com.rojas.library.shopping.application.port.in;

import com.rojas.library.shopping.application.views.CartView;
import org.springframework.modulith.NamedInterface;

import java.util.UUID;

@NamedInterface("api")
public interface ShoppingBackendUseCase {
    void createCart(UUID userId);
    CartView getByUserId(UUID userId);
    void removeToCart(UUID bookId);

    void cleanCart(UUID userId);
}
