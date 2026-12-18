package com.rojas.library.sales.infrastructure.persistence.repository;

import com.rojas.library.sales.application.port.out.SaleRepository;
import com.rojas.library.sales.domain.Sale;
import com.rojas.library.sales.domain.cart.CartItem;
import com.rojas.library.sales.infrastructure.persistence.entity.SaleEntity;
import com.rojas.library.sales.infrastructure.persistence.entity.SaleItemEntity;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

@Repository
public class SaleRepositoryImpl implements SaleRepository {
    private final JpaItemRepository jpaItemRepository;
    private final JpaSaleRepository jpaSaleRepository;

    public SaleRepositoryImpl(
            final JpaItemRepository jpaItemRepository,
            final JpaSaleRepository jpaSaleRepository
    ) {
        this.jpaItemRepository = jpaItemRepository;
        this.jpaSaleRepository = jpaSaleRepository;
    }

    @Override
    public void save(Sale sale) {
        var saleEntity = this.toEntity(sale);
        var listItemsEntities = this.toEntity(sale.getId(), sale.getItems());

        jpaSaleRepository.save(saleEntity);
        jpaItemRepository.saveAll(listItemsEntities);
    }

    @Override
    public Optional<Sale> findById(UUID id) {
        var saleData = jpaSaleRepository
                .findById(id);

        if (saleData.isEmpty()) return Optional.empty();

        var items = jpaItemRepository.findAllBySaleId(id);

        var sale = this.toDomain(saleData.get(), items);
        return Optional.of(sale);
    }

    private SaleEntity toEntity(Sale sale) {
        return new  SaleEntity(
                sale.getId(),
                sale.getUserId(),
                sale.getTotal(),
                sale.getCurrency().toString(),
                sale.getTimestamp(),
                sale.getStatus(),
                sale.getExternalTransactionId()
        );
    }

    private List<SaleItemEntity> toEntity(UUID saleId, Collection<CartItem> items) {
        return items.stream()
                .map(item -> new SaleItemEntity(
                        -1L,
                        saleId,
                        item.itemId(),
                        item.itemName(),
                        item.price(),
                        item.quantity()
                    )
                )
                .toList();
    }


    private Sale toDomain(SaleEntity saleData, List<SaleItemEntity> items) {
        return new Sale(
                saleData.getId(),
                saleData.getUserId(),
                items.stream().map(this::toDomain).collect(Collectors.toSet()),
                saleData.getTotal(),
                Currency.getInstance(saleData.getCurrency()),
                saleData.getTimestamp(),
                saleData.getStatus(),
                saleData.getExternalTransactionId()
        );
    }

    private CartItem toDomain(SaleItemEntity saleItemEntity) {
        return new CartItem(
                saleItemEntity.getItemId(),
                saleItemEntity.getItemName(),
                saleItemEntity.getPrice(),
                saleItemEntity.getQuantity()
        );
    }
}
