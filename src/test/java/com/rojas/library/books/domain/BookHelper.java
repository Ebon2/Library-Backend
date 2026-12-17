package com.rojas.library.books.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public class BookHelper {
    private UUID id = UUID.randomUUID();
    private String title = "Test Title";
    private String author = "Test Author";
    private LocalDate publicationDate = LocalDate.now();
    private int totalAccount = 1;
    private int activeLoans = 0;
    private PasteType pasteType = PasteType.HARD;
    private int pages = 1;
    private String dedicatory = null;
    private float sizeMb = 0F;
    private DigitalBookType type = DigitalBookType.PDF;
    private String typography = "Arial";
    private BigDecimal price =  BigDecimal.ZERO;

    public BookHelper setId(UUID id) {
        this.id = id;
        return this;
    }

    public BookHelper setTitle(String title) {
        this.title = title;
        return this;
    }

    public BookHelper setAuthor(String author) {
        this.author = author;
        return this;
    }

    public BookHelper setPublicationDate(LocalDate publicationDate) {
        this.publicationDate = publicationDate;
        return this;
    }

    public BookHelper setTotalAccount(int totalAccount) {
        this.totalAccount = totalAccount;
        return this;
    }

    public BookHelper setActiveLoans(int activeLoans) {
        this.activeLoans = activeLoans;
        return this;
    }

    public BookHelper setPasteType(PasteType pasteType) {
        this.pasteType = pasteType;
        return this;
    }

    public BookHelper setPages(int pages) {
        this.pages = pages;
        return this;
    }

    public BookHelper setDedicatory(String dedicatory) {
        this.dedicatory = dedicatory;
        return this;
    }

    public BookHelper setPrice(BigDecimal price) {
        this.price = price;
        return this;
    }



    public Book createPhysicalBook() {
        return new PhysicalBook(
                id,
                title,
                author,
                publicationDate,
                price,
                totalAccount,
                activeLoans,
                pasteType,
                pages,
                dedicatory
        );
    }

    public Book createDigitalBook() {
        return new DigitalBook(
                id, title, author, publicationDate, price, totalAccount, activeLoans,
                sizeMb, type, typography
        );
    }

    public BookHelper setSizeMb(float sizeMb) {
        this.sizeMb = sizeMb;
        return this;
    }

    public BookHelper setType(DigitalBookType type) {
        this.type = type;
        return this;
    }

    public BookHelper setTypography(String typography) {
        this.typography = typography;
        return this;
    }
}
