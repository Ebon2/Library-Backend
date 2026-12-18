package com.rojas.library.shopping.application.service;

import com.rojas.library.shopping.application.mapper.CartMapper;
import com.rojas.library.shopping.application.port.in.ShoppingUserUseCase;
import com.rojas.library.shopping.application.port.out.BookRepository;
import com.rojas.library.shopping.application.port.out.CartRepository;
import com.rojas.library.shopping.application.service.exception.BookNotFoundException;
import com.rojas.library.shopping.application.service.exception.CartNotFoundException;
import com.rojas.library.shopping.application.views.CartView;
import com.rojas.library.shopping.domain.events.ShoppingCartEvents;
import com.rojas.library.users.application.port.in.UserAuthUseCase;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@Transactional
public class ShoppingUserService implements ShoppingUserUseCase {
    private final CartRepository cartRepository;
    private final ApplicationEventPublisher publisher;
    private final UserAuthUseCase userAuthUseCase;
    private final BookRepository bookService;
    private final CartMapper cartMapper;

    public ShoppingUserService(
            final CartRepository cartRepository,
            final ApplicationEventPublisher publisher,
            final UserAuthUseCase userAuthUseCase,
            final BookRepository bookService,
            final CartMapper cartMapper
    ) {
        this.cartRepository  = cartRepository;
        this.publisher       = publisher;
        this.userAuthUseCase = userAuthUseCase;
        this.bookService     = bookService;
        this.cartMapper      = cartMapper;
    }

    @Override
    public CartView addToCart(UUID bookId, int quantity) {
        var currentUserId = userAuthUseCase.getCurrentUserId();

        var userCart = cartRepository
                .getCartByUserId(currentUserId)
                .orElseThrow(() -> new CartNotFoundException(currentUserId));

        var book = bookService
                .findById(bookId)
                .orElseThrow( () -> new BookNotFoundException(bookId));

        userCart.add(book, quantity);

        cartRepository.update(userCart);

        publisher.publishEvent(ShoppingCartEvents.CartItemAddedEvent(
                currentUserId,
                userAuthUseCase.getCurrentUserName(),
                bookId,
                quantity
        ));

        return cartMapper.cartToView(userCart);
    }

    @Override
    public CartView removeToCart(UUID bookId) {
        var currentUserId = userAuthUseCase.getCurrentUserId();

        var userCart = cartRepository
                .getCartByUserId(currentUserId)
                .orElseThrow(() -> new CartNotFoundException(currentUserId));

        userCart.remove(bookId);

        cartRepository.update(userCart);

        publisher.publishEvent(ShoppingCartEvents.itemsRemovedEvent(
                currentUserId,
                userAuthUseCase.getCurrentUserName(),
                List.of(bookId)
        ));

        return cartMapper.cartToView(userCart);
    }

    @Override
    public CartView modifyItemQuantify(Map<UUID, Integer> items) {
        if (items.isEmpty())
            throw new IllegalArgumentException("items cannot be empty");

        var currentUserId = userAuthUseCase.getCurrentUserId();

        var userCart = cartRepository
                .getCartByUserId(currentUserId)
                .orElseThrow(() -> new CartNotFoundException(currentUserId));

        items.forEach((bookId, quantity) -> {
            if(quantity < 0)
                throw new  IllegalArgumentException("quantity cannot be less than 0");

            if (quantity == 0) this.removeToCart(bookId);
        });

        userCart.updateItems(items);

        cartRepository.update(userCart);

        publisher.publishEvent(ShoppingCartEvents.updatedQuantity(
                currentUserId,
                userAuthUseCase.getCurrentUserName(),
                items
        ));

        return cartMapper.cartToView(userCart);
    }

    @Override
    @Transactional(readOnly = true)
    public CartView viewCart() {
        var currentUserId = userAuthUseCase.getCurrentUserId();

        var userCart = cartRepository
                .getCartByUserId(currentUserId)
                .orElseThrow(() -> new CartNotFoundException(currentUserId));

        return cartMapper.cartToView(userCart);
    }
}
