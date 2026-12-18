package com.rojas.library.books.domain;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@SuperBuilder(toBuilder = true)
public final class PhysicalBook extends Book{
    @Setter
    private PasteType pasteType;

    private int pages;

    @Setter
    private String dedicatory;

    public PhysicalBook(
            UUID id,
            String title,
            String author,
            LocalDate publicationDate,
            BigDecimal price,
            int totalCount,
            int activeLoans,
            PasteType pasteType,
            int pages,
            String dedicatory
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
            String title,
            String author,
            LocalDate publicationDate,
            BigDecimal price,
            int totalAccount,
            PasteType pasteType,
            int pages,
            String dedicatory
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