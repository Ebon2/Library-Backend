package com.rojas.library.books.domain;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Digital book entity representation, extends of book
 */
@Getter
@SuperBuilder(toBuilder = true)
public final class DigitalBook extends Book{
    private float sizeMB;

    @Setter
    @NonNull
    private DigitalBookType type;

    @Setter
    @NonNull
    private String typography;

    public DigitalBook(
            @NonNull UUID id,
            @NonNull String title,
            @NonNull String author,
            @NonNull LocalDate publicationDate,
            @NonNull BigDecimal price,
            int totalCount,
            int activeLoans,
            float sizeMB,
            @NonNull DigitalBookType type,
            @NonNull String typography
    ) {
        super(
                id,
                title,
                author,
                price,
                publicationDate,
                totalCount,
                activeLoans
        );
        this.sizeMB = sizeMB;
        this.type = type;
        this.typography = typography;
    }

    public static Book newBook(
            @NonNull String title,
            @NonNull String author,
            @NonNull LocalDate publicationDate,
            @NonNull BigDecimal price,
            int totalAccount,
            float sizeMB,
            @NonNull DigitalBookType type,
            @NonNull String typography
    ) {
        return new DigitalBook(
                UUID.randomUUID(),
                title,
                author,
                publicationDate,
                price,
                totalAccount,
                0,
                sizeMB,
                type,
                typography
        );
    }

    public void setSizeMB(float sizeMB) {
        if (sizeMB < 1)
            throw new IllegalArgumentException("sizeMB should be greater than 0");

        this.sizeMB = sizeMB;
    }
}
