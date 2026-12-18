package com.rojas.library.loans.domain;

import java.time.LocalDate;
import java.util.UUID;


public class Loan {
    private final UUID id;

    private final LocalDate creationDate;

    private final UUID bookId;

    private final UUID userId;

    private final String bookTitle;

    private final String userName;

    private LoanState state;

    public Loan(
            UUID id,
            LocalDate creationDate,
            UUID bookId,
            UUID userId,
            String bookTitle,
            String userName,
            LoanState state
    ) {
        this.bookTitle = bookTitle;
        this.userName = userName;
        if (creationDate.isAfter(LocalDate.now()))
            throw new IllegalArgumentException("creationDate cannot be in the future");

        this.id = id;
        this.creationDate = creationDate;
        this.bookId = bookId;
        this.userId = userId;
        this.state = state;
    }

    @Override
    public String toString() {
        return String.format("Libro: %s | Usuario: %s | Fecha: %s | Estado: %s",
                bookId, userId, creationDate, state);
    }

    /**
     * Sets {@code state} property as {@code LoanState.RETURNED}
     * @throws IllegalStateException when {@code state} is {@code LoanState.RETURNED}
     */
    public void returnBook() {
        if (state != LoanState.ACTIVE)
            throw new IllegalStateException("Book has been returned");

        state = LoanState.RETURNED;
    }

    /**
     * Create a new loan with new id, this date and state {@code LoanState.ACTIVE}
     * @param bookId book id to loan
     * @param userId user id to get the loan
     * @return a new loan
     */
    public static Loan newLoan(
            UUID bookId,
            UUID userId,
            String userName,
            String bookTitle
    ) {
        return new Loan(UUID.randomUUID(), LocalDate.now(), bookId, userId, bookTitle, userName, LoanState.ACTIVE);
    }

    public void deleteSelf() {
        if (state != LoanState.RETURNED)
            throw new IllegalStateException("Loan has not been returned");

        state = LoanState.DELETED;
    }

    public UUID getId() {
        return id;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public UUID getBookId() {
        return bookId;
    }

    public UUID getUserId() {
        return userId;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public String getUserName() {
        return userName;
    }

    public LoanState getState() {
        return state;
    }
}
