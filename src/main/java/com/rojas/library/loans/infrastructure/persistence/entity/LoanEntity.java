package com.rojas.library.loans.infrastructure.persistence.entity;

import com.rojas.library.loans.domain.LoanState;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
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

    @NotNull
    @Column(name = "username", nullable = false)
    private String username;

    @NotNull
    @Column(name = "book_title", nullable = false)
    private String bookTitle;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LoanState state;
}