package com.rojas.library.books.application.view;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.NonNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Schema(description = "Administrative response representation of a book, including full inventory metrics, active loans, and format-specific details")
public record BookAdminView(
        @Schema(
                description = "Unique identifier of the book",
                example = "550e8400-e29b-41d4-a716-446655440000",
                format = "uuid",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NonNull UUID id,

        @Schema(
                description = "Title of the book",
                example = "Clean Architecture",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NonNull String title,

        @Schema(
                description = "Full name of the book's author",
                example = "Robert C. Martin",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NonNull String author,

        @Schema(
                description = "Original publication date of the book",
                example = "2017-09-20",
                format = "date",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NonNull LocalDate publicationDate,

        @Schema(
                description = "Total number of copies registered in the library inventory",
                example = "10",
                minimum = "0",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        int totalAccount,

        @Schema(
                description = "Pice to sell the book",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NonNull
        BigDecimal price,

        @Schema(
                description = "Number of copies currently checked out on active loans",
                example = "2",
                minimum = "0",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        int activeLoans,

        @Schema(
                description = "Number of copies currently available for loan",
                example = "8",
                minimum = "0",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        int availableItems,

        @Schema(
                description = "Specific details if the book has a physical edition (present only for physical books)",
                requiredMode = Schema.RequiredMode.NOT_REQUIRED
        )
        BookDetails.Physical physicalDetails,

        @Schema(
                description = "Specific details if the book has a digital edition (present only for digital books)",
                requiredMode = Schema.RequiredMode.NOT_REQUIRED
        )
        BookDetails.Digital digitalDetails
) {
}