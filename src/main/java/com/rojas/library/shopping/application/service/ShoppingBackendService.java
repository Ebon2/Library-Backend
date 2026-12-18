package com.rojas.library.shopping.application.service;

import com.rojas.library.shopping.application.mapper.CartMapper;
import com.rojas.library.shopping.application.port.in.ShoppingBackendUseCase;
import com.rojas.library.shopping.application.port.out.CartRepository;
import com.rojas.library.shopping.application.service.exception.CartNotFoundException;
import com.rojas.library.shopping.application.service.exception.UserHasShoppingCartAlreadyException;
import com.rojas.library.shopping.application.views.CartView;
import com.rojas.library.shopping.domain.ShoppingCart;
import com.rojas.library.shopping.domain.events.ShoppingCartEvents;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class ShoppingBackendService implements ShoppingBackendUseCase {
    private final ApplicationEventPublisher publisher;
    private final CartMapper cartMapper;
    private final CartRepository cartRepository;

    @Override
    public void createCart(UUID userId){
        if (cartRepository.hasShoppingCartByUserId(userId)) {
            throw new UserHasShoppingCartAlreadyException(userId);
        }

        var car = ShoppingCart.newShoppingCar(userId);

        cartRepository.create(car);
        publisher.publishEvent(ShoppingCartEvents.createdEvent(
                car.getUserId()
        ));
    }

    @Override
    public CartView getByUserId(UUID userId) {
        return cartRepository.getCartByUserId(userId)
                .map(cartMapper::cartToView)
                .orElseThrow(() -> new CartNotFoundException(userId));
    }


    @Override
    public void removeToCart(UUID bookId) {
        var carts = cartRepository.getUserIdsByBookId(bookId);

        cartRepository.removeBook(bookId);

        carts.forEach(cart ->
                publisher.publishEvent(ShoppingCartEvents.itemsRemovedEvent(
                        cart,
                        "System",
                        List.of(bookId)
                ))
        );
    }

    @Override
    public void cleanCart(UUID userId) {
        var cart = cartRepository.getCartByUserId(userId)
                .orElseThrow(() -> new CartNotFoundException(userId));

        cart.clear();

        cartRepository.update(cart);
    }
}
