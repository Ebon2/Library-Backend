package com.rojas.library.books.infrastructure.persistence.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
<<<<<<< HEAD
import org.jspecify.annotations.NullUnmarked;
=======
>>>>>>> 14d6e2104eb7655cc7c3da0713d3bac8cbcb4fd8

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Entity
<<<<<<< HEAD
@NullUnmarked
=======
>>>>>>> 14d6e2104eb7655cc7c3da0713d3bac8cbcb4fd8
@Table(name = "books")
@SuppressWarnings("unused")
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
    @Column(nullable = false)
    private int totalCount;

    @Min(0)
    @Column(nullable = false)
    private int activeLoans;

    @Min(0)
    @NotNull
    @Column(name = "price", precision = 10, scale = 2, nullable = false)
    private BigDecimal price;

    @Version
<<<<<<< HEAD
    @SuppressWarnings("unused")
=======
>>>>>>> 14d6e2104eb7655cc7c3da0713d3bac8cbcb4fd8
    private long version;

    protected BookEntity() {
    }

    protected BookEntity(
            UUID id,
            String title,
            String author,
            LocalDate publicationDate,
            int totalCount,
            int activeLoans,
            BigDecimal price
    ) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.publicationDate = publicationDate;
        this.totalCount = totalCount;
        this.activeLoans = activeLoans;
        this.price = price;
    }

    public UUID getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(LocalDate publicationDate) {
        this.publicationDate = publicationDate;
    }

    public int getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(int totalCount) {
        this.totalCount = totalCount;
    }

    public int getActiveLoans() {
        return activeLoans;
    }

    public void setActiveLoans(int activeLoans) {
        this.activeLoans = activeLoans;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public long getVersion() {
        return version;
    }
}