package com.rojas.library.books.infrastructure.persistence.entity;

import com.rojas.library.books.domain.PasteType;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.UUID;

@Getter
@Setter
@Entity
@SuperBuilder
@NoArgsConstructor
@Table(name = "physical_books")
@PrimaryKeyJoinColumn(name = "id")
@EqualsAndHashCode(callSuper = true)
public final class PhysicalBookEntity extends BookEntity {

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private PasteType pasteType;

    @Column(nullable = false)
    private int pages;

    @Column(nullable = false)
    private String dedicatory;

}