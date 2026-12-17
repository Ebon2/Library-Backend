package com.rojas.library.loans.infrastructure.web.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

@Schema(description = "Request payload for creating a new book loan")
public record CreateLoanRequest(
        @Schema(
                description = "Unique identifier of the book to be borrowed",
                example = "550e8400-e29b-41d4-a716-446655440000",
                format = "uuid",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotNull
        UUID bookId
) {
}