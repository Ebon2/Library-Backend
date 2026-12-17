package com.rojas.library.books.infrastructure.web.request;

import com.rojas.library.books.domain.DigitalBookType;
import com.rojas.library.books.domain.PasteType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Schema(
        description = "Specific book details based on its format (Physical or Digital)",
        oneOf = {DetailsBookRequest.Physical.class, DetailsBookRequest.Digital.class},
        subTypes = {DetailsBookRequest.Physical.class, DetailsBookRequest.Digital.class}
)
public sealed interface DetailsBookRequest {

    @Schema(description = "Details specific to a physical book edition")
    record Physical(
            @Schema(
                    description = "Binding or cover type of the physical book",
                    requiredMode = Schema.RequiredMode.REQUIRED
            )
            @NotNull PasteType pasteType,

            @Schema(
                    description = "Total number of pages in the book",
                    example = "350",
                    minimum = "0",
                    requiredMode = Schema.RequiredMode.REQUIRED
            )
            @NotNull @Min(0) Integer pages,

            @Schema(
                    description = "Dedication note or inscription included in the physical copy",
                    example = "To my family, for their endless support.",
                    requiredMode = Schema.RequiredMode.REQUIRED
            )
            @NotBlank String dedicatory
    ) implements DetailsBookRequest {}

    @Schema(description = "Details specific to a digital book edition")
    record Digital(
            @Schema(
                    description = "File size of the digital book in megabytes (MB)",
                    example = "4.5",
                    minimum = "0.0",
                    requiredMode = Schema.RequiredMode.REQUIRED
            )
            @NotNull @DecimalMin("0.0") Float sizeMb,

            @Schema(
                    description = "File format of the digital book (e.g., PDF, EPUB)",
                    requiredMode = Schema.RequiredMode.REQUIRED
            )
            @NotNull DigitalBookType format,

            @Schema(
                    description = "Primary font or typography used in the digital edition",
                    example = "Garamond",
                    requiredMode = Schema.RequiredMode.REQUIRED
            )
            @NotBlank String typography
    ) implements DetailsBookRequest {}
}