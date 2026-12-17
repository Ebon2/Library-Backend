package com.rojas.library.books.domain;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@SuperBuilder(toBuilder = true)
public final class PhysicalBook extends Book{
    @Setter
    @NonNull
    private PasteType pasteType;

    private int pages;

    @Setter
    @NonNull
    private String dedicatory;

    public PhysicalBook(
            @NonNull UUID id,
            @NonNull String title,
            @NonNull String author,
            @NonNull LocalDate publicationDate,
            @NonNull BigDecimal price,
            int totalCount,
            int activeLoans,
            @NonNull PasteType pasteType,
            int pages,
            @NonNull String dedicatory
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
        this.pasteType = pasteType;
        this.pages = pages;
        this.dedicatory = dedicatory;
    }

    public static Book newBook(
            @NonNull String title,
            @NonNull String author,
            @NonNull LocalDate publicationDate,
            @NonNull BigDecimal price,
            int totalAccount,
            @NonNull PasteType pasteType,
            int pages,
            @NonNull String dedicatory
    ) {
        return new PhysicalBook(
                UUID.randomUUID(),
                title,
                author,
                publicationDate,
                price,
                totalAccount,
                0,
                pasteType,
                pages,
                dedicatory
        );
    }

    public void setPages(int pages) {
        if (pages < 1)
            throw new IllegalArgumentException("pages should be greater than 0");

        this.pages = pages;
    }
}