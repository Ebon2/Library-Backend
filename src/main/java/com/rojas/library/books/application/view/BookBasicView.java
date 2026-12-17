package com.rojas.library.books.application.view;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.NonNull;

import java.util.UUID;

@Schema(description = "Summary response representation of a book containing essential identification details")
public record BookBasicView(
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
        @NonNull String author
) {
}