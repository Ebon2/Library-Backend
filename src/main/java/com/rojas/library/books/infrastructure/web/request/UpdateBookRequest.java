package com.rojas.library.books.infrastructure.web.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.jspecify.annotations.Nullable;

import java.math.BigDecimal;
import java.time.LocalDate;

@Schema(description = "Request payload for updating an existing book's information and format details")
public record UpdateBookRequest(
        @Schema(
                description = "Title of the book",
                example = "Clean Architecture: A Craftsman's Guide to Software Structure and Design",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank String title,

        @Schema(
                description = "Full name of the book's author",
                example = "Robert C. Martin",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank String author,

        @Schema(
                description = "Original publication date of the book",
                example = "2017-09-20",
                format = "date",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotNull LocalDate publicationDate,

        @Schema(
                description = "Total number of copies available in the library inventory",
                example = "15",
                minimum = "0",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotNull @Min(0) Integer totalAccount,


        @Schema(
                description = "Pice to sell the book",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotNull
        @DecimalMin(value = "0.01")
        @DecimalMax(value = "99999999.99")
        @Digits(integer = 8, fraction = 2)
        BigDecimal price,

        @Schema(
                description = "Specific metadata if the book has a digital edition (optional)",
                requiredMode = Schema.RequiredMode.NOT_REQUIRED
        )
        @Valid DetailsBookRequest.@Nullable Digital digitalDetails,

        @Schema(
                description = "Specific metadata if the book has a physical edition (optional)",
                requiredMode = Schema.RequiredMode.NOT_REQUIRED
        )
        @Valid DetailsBookRequest.@Nullable Physical physicalDetails
) {
}