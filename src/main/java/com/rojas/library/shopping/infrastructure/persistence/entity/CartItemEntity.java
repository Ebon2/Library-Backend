package com.rojas.library.shopping.infrastructure.persistence.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "cart_items")
public class CartItemEntity {

    @EmbeddedId
    private CartItemId id;

    @NotNull
    @Embedded
    private BookSnapshot book;

    @Min(1)
    @Column(name = "quantity", nullable = false)
    private int quantity;


    @NotBlank
    @Column(name = "currency", nullable = false, length = 3)
    String currency;

    public CartItemEntity(UUID userId, UUID bookId, BookSnapshot book, int quantity) {
        this.id = new CartItemId(userId, bookId);
        this.book = book;
        this.quantity = quantity;
    }

    public UUID getUserId() {
        return id != null ? id.userId() : null;
    }

    public UUID getBookId() {
        return id != null ? id.bookId() : null;
    }

    @Embeddable
    public record CartItemId(
            @Column(name = "user_id", nullable = false) UUID userId,
            @Column(name = "book_id", nullable = false) UUID bookId
    ) implements Serializable {}

    @Embeddable
    public record BookSnapshot(
            @NotBlank
            @Column(name = "book_title", nullable = false)
            String title,

            @NotNull
            @Min(0)
            @Column(name = "price", nullable = false, precision = 10, scale = 2)
            BigDecimal price,

            @NotBlank
            @Column(name = "book_type", nullable = false)
            String bookType
    ) {}
}