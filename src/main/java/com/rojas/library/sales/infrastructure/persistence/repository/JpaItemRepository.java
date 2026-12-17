package com.rojas.library.sales.infrastructure.persistence.repository;

import com.rojas.library.sales.infrastructure.persistence.entity.SaleItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface JpaItemRepository extends JpaRepository<SaleItemEntity, Long> {
    List<SaleItemEntity> findAllBySaleId(UUID id);
}
