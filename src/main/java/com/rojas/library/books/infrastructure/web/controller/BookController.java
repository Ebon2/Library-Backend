package com.rojas.library.books.infrastructure.web.controller;

import com.rojas.library.books.application.port.in.BookUseCase;
import com.rojas.library.books.application.view.BookBasicView;
import com.rojas.library.books.application.view.BookView;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/books")
@Tag(name = "Books", description = "Endpoints for searching and retrieving book catalog details")
@SecurityRequirement(name = "basicAuth")
public class BookController {
    private final BookUseCase bookUseCase;

    public BookController(final BookUseCase bookUseCase) {
        this.bookUseCase = bookUseCase;
    }

    @Operation(
            summary = "Search books by title and optional format types",
            description = "Retrieves a list of matching books filtered by title and optionally restricted to specific book formats (e.g., PHYSICAL, DIGITAL)."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Books matching the search criteria retrieved successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            array = @ArraySchema(schema = @Schema(implementation = BookBasicView.class))
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Missing or invalid query parameters", content = @Content),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing Basic Auth credentials", content = @Content)
    })
    @GetMapping
    public ResponseEntity<List<BookBasicView>> searchBooks(
            @Parameter(
                    description = "Book title or partial title to search for",
                    example = "Clean Architecture",
                    required = true
            )
            @RequestParam @NotNull String title,

            @Parameter(
                    description = "Optional list of book format types to filter results (e.g., PHYSICAL, DIGITAL)",
                    example = "[\"PHYSICAL\", \"DIGITAL\"]"
            )
            @RequestParam(required = false) List<String> types
    ) {
        var list = (types == null || types.isEmpty())
                ? bookUseCase.findByTitle(title)
                : bookUseCase.findByTitleAndType(title, types);
        return ResponseEntity.ok(list);
    }

    @Operation(
            summary = "Get book details by ID",
            description = "Retrieves full public details of a specific book, including availability and format-specific metadata."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Book details retrieved successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = BookView.class)
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing Basic Auth credentials", content = @Content),
            @ApiResponse(responseCode = "404", description = "Book not found", content = @Content)
    })
    @GetMapping("/{id}")
    public ResponseEntity<BookView> getBookById(
            @Parameter(description = "Unique identifier of the book", example = "550e8400-e29b-41d4-a716-446655440000", required = true)
            @PathVariable UUID id
    ) {
        var result = bookUseCase.findById(id);
        return ResponseEntity.ok(result);
    }
}