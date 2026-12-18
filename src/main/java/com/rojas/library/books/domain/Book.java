package com.rojas.library.books.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Book abstract class with seal
 */
public sealed abstract class Book permits DigitalBook, PhysicalBook {
    private final UUID id;

    private String title;

    private String author;

    private LocalDate publicationDate;

    private BigDecimal price;

    private int totalCount;
    private int activeLoans;

    protected Book(
            UUID id,
            String title,
            String author,
            BigDecimal price,
            LocalDate publicationDate,
            int totalCount,
            int activeLoans
    ) {
        if (totalCount < 0)
            throw new IllegalArgumentException("The total count cannot be less than 0");

        if (activeLoans < 0)
            throw new IllegalArgumentException("Active loans cannot be negative");

        if (totalCount < activeLoans)
            throw new IllegalStateException("Active loans cannot exceed total count");

        if (price.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("The price cannot be less than 0");

        this.id              = id;
        this.title           = title;
        this.price           = price;
        this.author          = author;
        this.totalCount      = totalCount;
        this.activeLoans     = activeLoans;
        this.publicationDate = publicationDate;
    }

    /**
     * Add an active loan at the counter
     *
     * @throws IllegalStateException if {@code availableItems} is {@code 0} or lower
     */
    public void activateNewLoan() {
        if (availableItems() <= 0)
            throw new IllegalStateException("No available items for loan");

        activeLoans++;
    }

    /**
     * Reduce an active loan at the counter
     *
     * @throws IllegalStateException if {@code activeLoans} is {@code 0} or lower
     */
    public void returnBook() {
        if (activeLoans <= 0)
            throw new IllegalStateException("No active loans to return");

        activeLoans--;
    }

    /**
     * @return {@code totalCount - activeLoans}
     */
    public int availableItems() {
        return totalCount - activeLoans;
    }

    /**
     * Set the total count of items in the repo
     *
     * @param totalCount total counting
     * @throws IllegalStateException if {@code totalCount} is less that {@code 0}
     * @throws IllegalStateException if {@code totalCount} is less that {@code activeLoans}
     */
    public void setTotalCount(int totalCount) {
        if (totalCount < 0)
            throw new IllegalArgumentException("The total count cannot be less than 0");

        if (totalCount < activeLoans)
            throw new IllegalStateException("The total count cannot be less than active loans");

        this.totalCount = totalCount;
    }


    public void setPrice(BigDecimal price) {
        if (price.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("The price cannot be less than 0");

        this.price = price;
    }

    public UUID getId() {return this.id;}

    public String getTitle() {return this.title;}

    public String getAuthor() {return this.author;}

    public LocalDate getPublicationDate() {return this.publicationDate;}

    public BigDecimal getPrice() {return this.price;}

    public int getTotalCount() {return this.totalCount;}

    public int getActiveLoans() {return this.activeLoans;}

    public void setTitle(String title) {this.title = title;}

    public void setAuthor(String author) {this.author = author;}

    public void setPublicationDate(LocalDate publicationDate) {this.publicationDate = publicationDate;}
}