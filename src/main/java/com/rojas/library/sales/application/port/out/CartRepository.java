package com.rojas.library.sales.application.port.out;

import com.rojas.library.sales.domain.cart.Cart;
import org.springframework.modulith.NamedInterface;

import java.util.Optional;
import java.util.UUID;

@NamedInterface("requirements")
public interface CartRepository {

    Optional<Cart> getCartByUserId(UUID userId);
}
