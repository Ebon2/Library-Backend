package com.rojas.library.loans.infrastructure.persistence.entity;

import com.rojas.library.loans.domain.LoanState;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
<<<<<<< HEAD
import org.jspecify.annotations.NullUnmarked;
=======
>>>>>>> 14d6e2104eb7655cc7c3da0713d3bac8cbcb4fd8

import java.time.LocalDate;
import java.util.UUID;

@Entity
<<<<<<< HEAD
@NullUnmarked
=======
>>>>>>> 14d6e2104eb7655cc7c3da0713d3bac8cbcb4fd8
@Table(name = "loans")
public class LoanEntity {

    @Id
    private UUID id;

    @NotNull
    @Column(name = "creation_date", nullable = false)
    private LocalDate creationDate;

    @NotNull
    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @NotNull
    @Column(name = "book_id", nullable = false)
    private UUID bookId;

    @NotBlank
    @Column(name = "username", nullable = false)
    private String username;

    @NotBlank
    @Column(name = "book_title", nullable = false)
    private String bookTitle;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LoanState state;

    public LoanEntity(
            final UUID id,
            final LocalDate creationDate,
            final UUID userId,
            final UUID bookId,
            final String username,
            final String bookTitle,
            final LoanState state
    ) {
        this.id           = id;
        this.creationDate = creationDate;
        this.userId       = userId;
        this.bookId       = bookId;
        this.username     = username;
        this.bookTitle    = bookTitle;
        this.state        = state;
    }

    @SuppressWarnings("unused")
    protected LoanEntity() {}

    public UUID getId() {
        return id;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(final UUID userId) {
        this.userId = userId;
    }

    public UUID getBookId() {
        return bookId;
    }

    public void setBookId(final UUID bookId) {
        this.bookId = bookId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(final String username) {
        this.username = username;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(final String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public LoanState getState() {
        return state;
    }

    public void setState(final LoanState state) {
        this.state = state;
    }
}