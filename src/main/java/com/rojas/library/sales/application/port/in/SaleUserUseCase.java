package com.rojas.library.sales.application.port.in;

import com.rojas.library.sales.application.view.SaleView;
import com.rojas.library.sales.domain.SaleStatus;

import java.util.UUID;

public interface SaleUserUseCase {
    UUID sell(UUID idempotencyKey, String paymentMethodId);

    SaleStatus consultState(UUID saleId);

    SaleView getSale(UUID saleId);
}
