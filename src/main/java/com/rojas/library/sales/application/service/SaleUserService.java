package com.rojas.library.sales.application.service;

import com.rojas.library.sales.application.port.in.SaleUserUseCase;
import com.rojas.library.sales.application.port.out.CartRepository;
import com.rojas.library.sales.application.port.out.SaleRepository;
import com.rojas.library.sales.application.service.execption.ActualUserIsNotTheOwnerException;
import com.rojas.library.sales.application.service.execption.CartNotFoundException;
import com.rojas.library.sales.application.service.execption.SaleNotFoundException;
import com.rojas.library.sales.application.view.CartItemView;
import com.rojas.library.sales.application.view.SaleView;
import com.rojas.library.sales.domain.Sale;
import com.rojas.library.sales.domain.SaleStatus;
import com.rojas.library.sales.domain.cart.CartItem;
import com.rojas.library.users.application.port.in.UserAuthUseCase;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Currency;
import java.util.UUID;

@Service
@Transactional
public class SaleUserService implements SaleUserUseCase {
    private final ApplicationEventPublisher publisher;
    private final UserAuthUseCase userAuthUseCase;
    private final CartRepository cartRepository;
    private final SaleRepository saleRepository;

    public SaleUserService(
            final ApplicationEventPublisher publisher,
            final UserAuthUseCase userAuthUseCase,
            final CartRepository cartRepository,
            final SaleRepository saleRepository
    ) {
        this.publisher       = publisher;
        this.userAuthUseCase = userAuthUseCase;
        this.cartRepository  = cartRepository;
        this.saleRepository  = saleRepository;
    }

    @Override
    public UUID sell(UUID idempotencyKey, String paymentMethodId) {
        var userId = userAuthUseCase.getCurrentUserId();
        var userCart = cartRepository
                .getCartByUserId(userId)
                .orElseThrow(() -> new CartNotFoundException(userId));

        var sale = Sale.newSell(userId, userCart, Currency.getInstance("MXN"));
        saleRepository.save(sale);

        publisher.publishEvent(new SaleApplicationEvents.ProcessPaymentCommandEvent(
                idempotencyKey, sale.getId(), userId, paymentMethodId, sale.getTotal(), sale.getCurrency()
        ));

        return sale.getId();
    }

    @Override
    @Transactional(readOnly = true)
    public SaleStatus consultState(UUID saleId) {
        var sale = saleRepository.findById(saleId)
                .orElseThrow(() -> new SaleNotFoundException(saleId));

        var currentUserId = userAuthUseCase.getCurrentUserId();

        if (!sale.getUserId().equals(currentUserId))
            throw new ActualUserIsNotTheOwnerException(sale.getId(), currentUserId);

        return sale.getStatus();
    }

    @Override
    @Transactional(readOnly = true)
    public SaleView getSale(UUID saleId) {
        var sale = saleRepository.findById(saleId)
                .orElseThrow(() -> new SaleNotFoundException(saleId));

        var currentUserId = userAuthUseCase.getCurrentUserId();

        if (!sale.getUserId().equals(currentUserId))
            throw new ActualUserIsNotTheOwnerException(sale.getId(), currentUserId);

        return this.toView(sale);
    }

    private SaleView toView(Sale sale) {
        return new SaleView(
                sale.getId(),
                sale.getUserId(),
                sale.getItems().stream().map(this::toView).toList(),
                sale.getTotal(),
                sale.getCurrency(),
                sale.getTimestamp(),
                sale.getStatus()
        );
    }

    private CartItemView toView(CartItem cartItem) {
        return new CartItemView(
                cartItem.itemId(),
                cartItem.itemName(),
                cartItem.price(),
                cartItem.quantity()
        );
    }
}