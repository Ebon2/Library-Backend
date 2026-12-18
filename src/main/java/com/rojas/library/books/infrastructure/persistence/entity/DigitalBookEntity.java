package com.rojas.library.books.infrastructure.persistence.entity;

import com.rojas.library.books.domain.DigitalBookType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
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
@Table(name = "digital_books")
@PrimaryKeyJoinColumn(name = "id")
public class DigitalBookEntity extends BookEntity {

    @Positive
    @Column(nullable = false, name = "size_mb")
    private float sizeMB;

    @NotNull
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private DigitalBookType type;

    @NotBlank
    @Column(nullable = false)
    private String typography;

<<<<<<< HEAD
    @SuppressWarnings("unused")
=======
>>>>>>> 14d6e2104eb7655cc7c3da0713d3bac8cbcb4fd8
    protected DigitalBookEntity() {
    }

    public DigitalBookEntity(
            UUID id,
            String title,
            String author,
            LocalDate publicationDate,
            int totalCount,
            int activeLoans,
            BigDecimal price,
            float sizeMB,
            DigitalBookType type,
            String typography
    ) {
        super(id, title, author, publicationDate, totalCount, activeLoans, price);
        this.sizeMB = sizeMB;
        this.type = type;
        this.typography = typography;
    }

    public float getSizeMB() {
        return sizeMB;
    }

    public void setSizeMB(float sizeMB) {
        this.sizeMB = sizeMB;
    }

    public DigitalBookType getType() {
        return type;
    }

    public void setType(DigitalBookType type) {
        this.type = type;
    }

    public String getTypography() {
        return typography;
    }

    public void setTypography(String typography) {
        this.typography = typography;
    }
}