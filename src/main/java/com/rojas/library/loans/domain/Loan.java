package com.rojas.library.loans.domain;

import lombok.Getter;
import lombok.NonNull;

import java.time.LocalDate;
import java.util.UUID;

/**
 * Loan representation, with book and user
 */
@Getter
public class Loan {
    @NonNull
    private final UUID id;

    @NonNull
    private final LocalDate creationDate;

    @NonNull
    private final UUID bookId;

    @NonNull
    private final UUID userId;

    @NonNull
    private final String bookTitle;

    @NonNull
    private final String userName;

    @NonNull
    private LoanState state;

    public Loan(
            @NonNull UUID id,
            @NonNull LocalDate creationDate,
            @NonNull UUID bookId,
            @NonNull UUID userId,
            @NonNull String bookTitle,
            @NonNull String userName,
            @NonNull LoanState state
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
            @NonNull UUID bookId,
            @NonNull UUID userId,
            @NonNull String userName,
            @NonNull String bookTitle
    ) {
        return new Loan(UUID.randomUUID(), LocalDate.now(), bookId, userId, bookTitle, userName, LoanState.ACTIVE);
    }

    public void deleteSelf() {
        if (state != LoanState.RETURNED)
            throw new IllegalStateException("Loan has not been returned");

        state = LoanState.DELETED;
    }
}
