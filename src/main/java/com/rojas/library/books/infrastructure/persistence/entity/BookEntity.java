package com.rojas.library.books.infrastructure.persistence.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Entity
@NoArgsConstructor
@SuperBuilder
@Table(name = "books")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class BookEntity {

    @Id
    private UUID id;

    @NotBlank
    @Column(length = 100, nullable = false)
    private String title;

    @NotBlank
    @Column(length = 100, nullable = false)
    private String author;

    @NotNull
    @Column(nullable = false)
    private LocalDate publicationDate;

    @Min(0)
    @NotNull
    @Column(nullable = false)
    private Integer totalCount;

    @Min(0)
    @NotNull
    @Column(nullable = false)
    private Integer activeLoans;

    @Min(0)
    @NotNull
    @Column(name = "price", precision = 10, scale = 2)
    private BigDecimal price;

    @Version
    private Long version;
}