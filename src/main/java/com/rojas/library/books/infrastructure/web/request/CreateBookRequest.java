package com.rojas.library.books.infrastructure.web.request;

import com.rojas.library.books.application.view.BookDetails;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.jspecify.annotations.Nullable;

import java.math.BigDecimal;
import java.time.LocalDate;

@Schema(description = "Request payload for registering a new physical or digital book")
public record CreateBookRequest(
        @Schema(
                description = "Full title of the book",
                example = "Clean Architecture",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank
        String title,

        @Schema(
                description = "Full name of the primary author",
                example = "Robert C. Martin",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank
        String author,

        @Schema(
                description = "Original publication date of the book",
                example = "2017-09-20",
                format = "date",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotNull
        LocalDate publicationDate,

        @Schema(
                description = "Total number of copies available in the library inventory",
                example = "10",
                minimum = "0",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @Min(0)
        int totalAccount,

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
                description = "Specific details for a physical edition (mutually exclusive with digitalDetails)",
                requiredMode = Schema.RequiredMode.NOT_REQUIRED
        )
        @Valid BookDetails.@Nullable Physical physicalDetails,

        @Schema(
                description = "Specific details for a digital edition (mutually exclusive with physicalDetails)",
                requiredMode = Schema.RequiredMode.NOT_REQUIRED
        )
        @Valid BookDetails.@Nullable Digital digitalDetails
) {}