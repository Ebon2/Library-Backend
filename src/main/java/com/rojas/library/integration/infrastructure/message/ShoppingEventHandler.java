package com.rojas.library.integration.infrastructure.message;

import com.rojas.library.books.domain.events.BookDeletedEvent;
import com.rojas.library.sales.domain.events.SalePaidSolicitedEvent;
import com.rojas.library.shopping.application.port.in.ShoppingBackendUseCase;
import com.rojas.library.users.domain.events.UserCreatedEvent;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

@Component
public class ShoppingEventHandler {
    public ShoppingEventHandler(final ShoppingBackendUseCase service) {
        this.service = service;
    }

    private final ShoppingBackendUseCase service;

    @ApplicationModuleListener
    public void on(BookDeletedEvent e) {
        service.removeToCart(e.bookId());
    }

    @ApplicationModuleListener
    public void on(UserCreatedEvent e) {
        service.createCart(e.userId());
    }

    @ApplicationModuleListener
    public void on(SalePaidSolicitedEvent e) {
        service.cleanCart(e.actorId());
    }
}
