package com.rojas.library.sales.application.port.out;

import com.rojas.library.sales.domain.Sale;
import com.rojas.library.sales.domain.SaleStatus;

import java.util.Optional;
import java.util.UUID;

public interface SaleRepository {
    void save(Sale sale);

    Optional<Sale> findById(UUID id);

}
