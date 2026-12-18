package com.rojas.library.books.infrastructure.persistence.entity;

import com.rojas.library.books.domain.PasteType;
import jakarta.persistence.*;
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
@SuppressWarnings("unused")
>>>>>>> 14d6e2104eb7655cc7c3da0713d3bac8cbcb4fd8
@Table(name = "physical_books")
@PrimaryKeyJoinColumn(name = "id")
public class PhysicalBookEntity extends BookEntity {

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private PasteType pasteType;

    @Column(nullable = false)
    private int pages;

    public PhysicalBookEntity(
            UUID id,
            String title,
            String author,
            LocalDate publicationDate,
            int totalCount,
            int activeLoans,
            BigDecimal price,
            PasteType pasteType,
            int pages,
            String dedicatory
    ) {
        super(id, title, author, publicationDate, totalCount, activeLoans, price);
        this.pasteType = pasteType;
        this.pages = pages;
        this.dedicatory = dedicatory;
    }

    @Column(nullable = false)
    private String dedicatory;

<<<<<<< HEAD
    @SuppressWarnings("unused")
=======
    public PhysicalBookEntity(PasteType pasteType, int pages, String dedicatory) {
        this.pasteType = pasteType;
        this.pages = pages;
        this.dedicatory = dedicatory;
    }

>>>>>>> 14d6e2104eb7655cc7c3da0713d3bac8cbcb4fd8
    public PhysicalBookEntity() {
    }

    public PasteType getPasteType() {
        return this.pasteType;
    }

    public int getPages() {
        return this.pages;
    }

    public String getDedicatory() {
        return this.dedicatory;
    }

    public void setPasteType(PasteType pasteType) {
        this.pasteType = pasteType;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public void setDedicatory(String dedicatory) {
        this.dedicatory = dedicatory;
    }
}