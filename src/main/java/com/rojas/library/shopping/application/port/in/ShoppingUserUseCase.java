package com.rojas.library.shopping.application.port.in;

import com.rojas.library.shopping.application.views.CartView;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.UUID;

public interface ShoppingUserUseCase {

    CartView addToCart(UUID bookId, int quantity);

    CartView removeToCart(UUID bookId);

    CartView modifyItemQuantify(Map<UUID, Integer> items);

    @Transactional(readOnly = true)
    CartView viewCart();
}
