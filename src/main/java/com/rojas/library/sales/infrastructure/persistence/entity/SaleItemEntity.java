package com.rojas.library.sales.infrastructure.persistence.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.jspecify.annotations.NullUnmarked;
import org.jspecify.annotations.Nullable;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@NullUnmarked
@Table(name = "items_snapshot")
public class SaleItemEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private @Nullable Long id;

    @NotNull
    @Column(name = "sale_id", nullable = false)
    private UUID saleId;

    @NotNull
    @Column(name = "item_id", nullable = false)
    private UUID itemId;

    @NotBlank
    @Column(name = "item_name", nullable = false)
    private String itemName;

    @Min(0)
    @NotNull
    @Column(name = "price", precision = 10, scale = 2, nullable = false)
    private BigDecimal price;

    @Min(1)
    @Column(nullable = false)
    private int quantity;

    public SaleItemEntity(
            final @Nullable Long id,
            final UUID saleId,
            final UUID itemId,
            final String itemName,
            final BigDecimal price,
            final int quantity
    ) {
        this.id = id;
        this.saleId = saleId;
        this.itemId = itemId;
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }

    @SuppressWarnings("unused")
    protected SaleItemEntity() {
    }

    public @Nullable Long getId() {
        return id;
    }

    public UUID getSaleId() {
        return saleId;
    }

    public void setSaleId(final UUID saleId) {
        this.saleId = saleId;
    }

    public UUID getItemId() {
        return itemId;
    }

    public void setItemId(final UUID itemId) {
        this.itemId = itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(final String itemName) {
        this.itemName = itemName;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(final BigDecimal price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(final int quantity) {
        this.quantity = quantity;
    }
}