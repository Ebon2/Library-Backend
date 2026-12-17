package com.rojas.library.sales.infrastructure.persistence.repository;

import com.rojas.library.sales.infrastructure.persistence.entity.SaleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JpaSaleRepository extends JpaRepository<SaleEntity, UUID> {
}
