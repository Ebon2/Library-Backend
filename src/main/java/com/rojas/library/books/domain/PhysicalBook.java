package com.rojas.library.books.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public final class PhysicalBook extends Book {
    private PasteType pasteType;

    private int pages;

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
        this.pasteType  = pasteType;
        this.pages      = pages;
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

    public PasteType getPasteType() {return this.pasteType;}

    public int getPages() {return this.pages;}

    public String getDedicatory() {return this.dedicatory;}

    public void setPasteType(PasteType pasteType) {this.pasteType = pasteType;}

    public void setDedicatory(String dedicatory) {this.dedicatory = dedicatory;}
}