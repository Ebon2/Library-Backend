package com.rojas.library.sales.application.service;

import com.rojas.library.sales.application.port.in.SaleBackendUseCase;
import com.rojas.library.sales.application.port.out.PayRoll;
import com.rojas.library.sales.application.port.out.SaleRepository;
import com.rojas.library.sales.domain.events.SaleEvents;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class SaleBackendService implements SaleBackendUseCase {
    private final PayRoll payRoll;
    private final SaleRepository saleRepository;
    private final ApplicationEventPublisher publisher;

    public void handlePayment(
            UUID idempotencyKey,
            @NonNull UUID id,
            UUID userId,
            String paymentMethodId,
            @NonNull BigDecimal total,
            @NonNull Currency currency
    ) {
        var result = payRoll.pay(
                idempotencyKey,
                id,
                userId,
                paymentMethodId,
                total,
                currency
        );

        var sale = saleRepository.findById(id).orElseThrow();
        switch (result.status()) {
            case SUCCESS -> {
                sale.markAsPaid(result.externalTransactionId());
                saleRepository.save(sale);
                publisher.publishEvent(SaleEvents.paidSuccess(
                        sale.getUserId(),
                        "SYSTEM",
                        sale.getId(),
                        result.externalTransactionId(),
                        sale.getTotal(),
                        sale.getCurrency()
                ));
            }
            case FAILED -> {
                sale.markAsFailed();
                saleRepository.save(sale);
                publisher.publishEvent(SaleEvents.paidDeclined(
                        sale.getUserId(),
                        "SYSTEM",
                        sale.getId(),
                        result.failureCode(),
                        result.failureMessage()
                ));
            }
            case PENDING -> { /* waiting webhook */ }
        }
    }
}
