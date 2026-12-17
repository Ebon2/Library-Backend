package com.rojas.library.sales.infrastructure.message;

import com.rojas.library.sales.application.port.in.SaleBackendUseCase;
import com.rojas.library.sales.application.service.SaleApplicationEvents;
import lombok.RequiredArgsConstructor;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InternalMessageHandler {
    private final SaleBackendUseCase service;

    @ApplicationModuleListener
    public void on(SaleApplicationEvents.ProcessPaymentCommandEvent e) {
        service.handlePayment(
                e.idempotencyKey(),
                e.id(),
                e.userId(),
                e.paymentMethodId(),
                e.total(),
                e.currency()
        );
    }
}
