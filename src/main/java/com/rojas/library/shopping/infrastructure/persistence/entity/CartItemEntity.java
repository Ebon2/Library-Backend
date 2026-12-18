package com.rojas.library.shopping.infrastructure.persistence.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.jspecify.annotations.NullUnmarked;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@NullUnmarked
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

    public CartItemEntity(final CartItemId id, final BookSnapshot book, final int quantity, final String currency) {
        this.id       = id;
        this.book     = book;
        this.quantity = quantity;
        this.currency = currency;
    }

    public CartItemEntity() {
    }

    public UUID getUserId() {
        return id != null ? id.userId() : null;
    }

    public UUID getBookId() {
        return id != null ? id.bookId() : null;
    }

    public CartItemId getId() {
        return id;
    }

    public void setId(final CartItemId id) {
        this.id = id;
    }

    public BookSnapshot getBook() {
        return book;
    }

    public void setBook(final BookSnapshot book) {
        this.book = book;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(final int quantity) {
        this.quantity = quantity;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(final String currency) {
        this.currency = currency;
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