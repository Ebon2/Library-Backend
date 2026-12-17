package com.rojas.library.books.application.view;

import com.rojas.library.books.domain.DigitalBookType;
import com.rojas.library.books.domain.PasteType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.NonNull;

@Schema(
        description = "Format-specific details of a book (Physical or Digital)",
        oneOf = {BookDetails.Physical.class, BookDetails.Digital.class},
        subTypes = {BookDetails.Physical.class, BookDetails.Digital.class}
)
public sealed interface BookDetails {

    @Schema(description = "Details specific to a physical book edition")
    record Physical(
            @Schema(
                    description = "Binding or cover type of the physical book",
                    requiredMode = Schema.RequiredMode.REQUIRED
            )
            @NonNull PasteType pasteType,

            @Schema(
                    description = "Total number of pages in the book",
                    example = "350",
                    minimum = "0",
                    requiredMode = Schema.RequiredMode.REQUIRED
            )
            int pages,

            @Schema(
                    description = "Dedication note or inscription included in the physical copy",
                    example = "To my family, for their endless support.",
                    requiredMode = Schema.RequiredMode.REQUIRED
            )
            @NonNull String dedicatory
    ) implements BookDetails {}

    @Schema(description = "Details specific to a digital book edition")
    record Digital(
            @Schema(
                    description = "File size of the digital book in megabytes (MB)",
                    example = "4.5",
                    minimum = "0.0",
                    requiredMode = Schema.RequiredMode.REQUIRED
            )
            float sizeMb,

            @Schema(
                    description = "File format of the digital book (e.g., PDF, EPUB)",
                    requiredMode = Schema.RequiredMode.REQUIRED
            )
            @NonNull DigitalBookType format,

            @Schema(
                    description = "Primary font or typography used in the digital edition",
                    example = "Garamond",
                    requiredMode = Schema.RequiredMode.REQUIRED
            )
            @NonNull String typography
    ) implements BookDetails {}
}