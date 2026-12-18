package com.rojas.library.integration.infrastructure.adapter;

import com.rojas.library.sales.application.port.out.CartRepository;
import com.rojas.library.sales.domain.cart.Cart;
import com.rojas.library.sales.domain.cart.CartItem;
import com.rojas.library.shopping.application.port.in.ShoppingBackendUseCase;
import com.rojas.library.shopping.application.views.CartView;
import com.rojas.library.shopping.application.views.ShoppingItemView;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class SalesCartRepositoryAdapter implements CartRepository {
    private final ShoppingBackendUseCase cartRepository;

    public SalesCartRepositoryAdapter(final ShoppingBackendUseCase cartRepository) {
        this.cartRepository = cartRepository;
    }

    @Override
    public Optional<Cart> getCartByUserId(UUID userId) {
        try {
            var cart = cartRepository.getByUserId(userId);

            return this.map(cart);
        } catch (RuntimeException ignored) {
            return Optional.empty();
        }
    }

    private Optional<Cart> map(CartView cart) {
        return Optional.of(
                new Cart(
                        cart.userId(),
                        cart.products()
                                .stream()
                                .map(this::map)
                                .collect(Collectors.toSet())
                )
        );
    }

    private CartItem map(ShoppingItemView item) {
        return new CartItem(
                item.bookId(),
                item.bookTitle(),
                item.bookPrice(),
                item.quantity()
        );
    }
}
