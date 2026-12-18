package com.rojas.library.books.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Digital book entity representation, extends of book
 */
public final class DigitalBook extends Book {
    private float sizeMB;

    private DigitalBookType type;

    private String typography;

    public DigitalBook(
            UUID id,
            String title,
            String author,
            LocalDate publicationDate,
            BigDecimal price,
            int totalCount,
            int activeLoans,
            float sizeMB,
            DigitalBookType type,
            String typography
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
        this.sizeMB     = sizeMB;
        this.type       = type;
        this.typography = typography;
    }

    public static Book newBook(
            String title,
            String author,
            LocalDate publicationDate,
            BigDecimal price,
            int totalAccount,
            float sizeMB,
            DigitalBookType type,
            String typography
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

    public float getSizeMB() {return this.sizeMB;}

    public DigitalBookType getType() {return this.type;}

    public String getTypography() {return this.typography;}

    public void setType(DigitalBookType type) {this.type = type;}

    public void setTypography(String typography) {this.typography = typography;}
}
