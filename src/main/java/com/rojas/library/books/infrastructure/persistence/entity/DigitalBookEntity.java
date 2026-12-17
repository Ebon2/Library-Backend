package com.rojas.library.books.infrastructure.persistence.entity;

import com.rojas.library.books.domain.DigitalBookType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
@EqualsAndHashCode(callSuper = true)
@Table(name = "digital_books")
@PrimaryKeyJoinColumn(name = "id")
public final class DigitalBookEntity extends BookEntity {


    @Column(nullable = false, name = "size_mb")
    private float sizeMB;

    @NotNull
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private DigitalBookType type;

    @NotBlank
    @Column(nullable = false)
    private String typography;
}