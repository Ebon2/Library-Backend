package com.rojas.library.books.domain;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Book abstract class with seal
 */
@Getter
@SuperBuilder(toBuilder = true)
public sealed abstract class Book permits DigitalBook, PhysicalBook {
    @NonNull
    private final UUID id;

    @Setter
    @NonNull
    private String title;

    @Setter
    @NonNull
    private String author;

    @Setter
    @NonNull
    private LocalDate publicationDate;

    @NonNull
    private BigDecimal price;

    private int totalCount;
    private int activeLoans;

    protected Book(
            @NonNull UUID id,
            @NonNull String title,
            @NonNull String author,
            @NonNull BigDecimal price,
            @NonNull LocalDate publicationDate,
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

        this.id = id;
        this.title = title;
        this.price = price;
        this.author = author;
        this.totalCount = totalCount;
        this.activeLoans = activeLoans;
        this.publicationDate = publicationDate;
    }

    /**
     * Add an active loan at the counter
     * @throws IllegalStateException if {@code availableItems} is {@code 0} or lower
     */
    public void activateNewLoan() {
        if (availableItems() <= 0)
            throw new IllegalStateException("No available items for loan");

        activeLoans++;
    }

    /**
     * Reduce an active loan at the counter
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


    public void setPrice(@NonNull BigDecimal price) {
        if (price.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("The price cannot be less than 0");

        this.price = price;
    }
}