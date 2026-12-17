package com.rojas.library.loans.application.view;

import com.rojas.library.loans.domain.LoanState;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.NonNull;

import java.time.LocalDate;
import java.util.UUID;

@Schema(description = "Response representation of a book loan record")
public record LoanView(
        @Schema(
                description = "Unique identifier of the loan",
                example = "550e8400-e29b-41d4-a716-446655440000",
                format = "uuid",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NonNull UUID id,

        @Schema(
                description = "Username of the member who borrowed the book",
                example = "jrojas_dev",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NonNull String userName,

        @Schema(
                description = "Title of the borrowed book",
                example = "Clean Architecture",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NonNull String bookTitle,

        @Schema(
                description = "Current status of the loan",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NonNull LoanState state,

        @Schema(
                description = "Date when the loan was registered",
                example = "2026-11-22",
                format = "date",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NonNull LocalDate creationDate
) {}