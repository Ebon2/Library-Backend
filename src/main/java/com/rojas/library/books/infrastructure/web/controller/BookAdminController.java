package com.rojas.library.books.infrastructure.web.controller;

import com.rojas.library.books.application.port.in.BookAdminUseCase;
import com.rojas.library.books.application.view.BookAdminView;
import com.rojas.library.books.application.view.BookBasicView;
import com.rojas.library.books.infrastructure.web.request.CreateBookRequest;
import com.rojas.library.books.infrastructure.web.request.UpdateBookRequest;
import com.rojas.library.shared.infrastructure.config.handler.ErrorResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/admin/books")
@Tag(name = "Admin - Books", description = "Administrative endpoints for managing the library book catalog and inventory")
@SecurityRequirement(name = "basicAuth")
public class BookAdminController {
    private final BookAdminUseCase bookAdminUseCase;

    public BookAdminController(final BookAdminUseCase bookAdminUseCase) {
        this.bookAdminUseCase = bookAdminUseCase;
    }

    @Operation(
            summary = "List all books",
            description = "Retrieves a complete summary list of all physical and digital books registered in the catalog."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Book list retrieved successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            array = @ArraySchema(schema = @Schema(implementation = BookBasicView.class))
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing Basic Auth credentials", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden - Administrator privileges required", content = @Content)
    })
    @GetMapping
    public ResponseEntity<List<BookBasicView>> findAllBooksAdmin() {
        var result = bookAdminUseCase.findAll();
        return ResponseEntity.ok(result);
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(
            operationId = "createBookAdmin",
            summary = "Create a new book",
            description = "Registers a new physical or digital book in the catalog. Exactly one of `physicalDetails` or `digitalDetails` must be provided, never both."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Book created successfully",
                    headers = @Header(
                            name = "Location",
                            description = "URI of the newly created book resource",
                            schema = @Schema(type = "string", format = "uri")
                    ),
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = BookAdminView.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request payload or mutually exclusive physical/digital details violated",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing Basic Auth credentials", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden - Administrator privileges required", content = @Content)
    })
    public ResponseEntity<BookAdminView> createBookAdmin(
            @Valid @RequestBody CreateBookRequest req
    ) {
        if ((req.digitalDetails() == null) == (req.physicalDetails() == null)) {
            return ResponseEntity.badRequest().build();
        }

        var newBook = switch (req) {
            case CreateBookRequest(var title, var author, var date, var total, var price, var physical, var ignored)
                    when physical != null -> bookAdminUseCase.createPhysicalBook(
                    title, author, date, price, total,
                    physical.pasteType(), physical.pages(), physical.dedicatory()
            );
            case CreateBookRequest(var title, var author, var date, var total, var price, var ignored, var digital) ->
                    bookAdminUseCase.createDigital(
                            title, author, date, price, total,
                            digital.sizeMb(), digital.format(), digital.typography()
                    );
        };

        URI url = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(newBook.id())
                .toUri();

        return ResponseEntity.created(url).body(newBook);
    }

    @PostMapping(value = "/batch", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(
            summary = "Create multiple books in batch",
            description = "Registers a batch of physical and/or digital books in a single request. Each entry must specify either `physicalDetails` or `digitalDetails`, never both."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Books created successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            array = @ArraySchema(schema = @Schema(implementation = BookAdminView.class))
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request payload or one or more items have ambiguous physical/digital details",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing Basic Auth credentials", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden - Administrator privileges required", content = @Content)
    })
    public ResponseEntity<List<BookAdminView>> createBookBatchAdmin(
            @RequestBody List<@Valid CreateBookRequest> reqList
    ) {
        ArrayList<BookAdminView> newBooks = new ArrayList<>();

        for (CreateBookRequest req : reqList) {
            if ((req.digitalDetails() == null) == (req.physicalDetails() == null)) {
                return ResponseEntity.badRequest().build();
            }

            var newBook = switch (req) {
                case CreateBookRequest(var title, var author, var date, var total, var price, var physical, var ignored)
                        when physical != null -> bookAdminUseCase.createPhysicalBook(
                        title, author, date, price, total,
                        physical.pasteType(), physical.pages(), physical.dedicatory()
                );
                case CreateBookRequest(var title, var author, var date, var total, var price, var ignored, var digital) ->
                        bookAdminUseCase.createDigital(
                                title, author, date, price, total,
                                digital.sizeMb(), digital.format(), digital.typography()
                        );
            };
            newBooks.add(newBook);
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(newBooks);
    }

    @Operation(
            summary = "Get book administrative details by ID",
            description = "Retrieves full administrative information for a specific book, including total inventory, active loans, available items, and format-specific metadata."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Book administrative details retrieved successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = BookAdminView.class)
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing Basic Auth credentials", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden - Administrator privileges required", content = @Content),
            @ApiResponse(responseCode = "404", description = "Book not found", content = @Content)
    })
    @GetMapping("/{id}")
    public ResponseEntity<BookAdminView> findBookByIdAdmin(
            @Parameter(description = "Unique identifier of the book", example = "550e8400-e29b-41d4-a716-446655440000", required = true)
            @PathVariable UUID id
    ) {
        var result = bookAdminUseCase.findById(id);
        return ResponseEntity.ok(result);
    }

    @Operation(
            summary = "Update an existing book by ID",
            description = "Updates the metadata, inventory count, and format-specific details of an existing book. Exactly one of `physicalDetails` or `digitalDetails` must be provided."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Book updated successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = BookAdminView.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request payload or mutually exclusive physical/digital details violated",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing Basic Auth credentials", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden - Administrator privileges required", content = @Content),
            @ApiResponse(responseCode = "404", description = "Book not found", content = @Content)
    })
    @PutMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<BookAdminView> updateById(
            @Parameter(description = "Unique identifier of the book to update", example = "550e8400-e29b-41d4-a716-446655440000", required = true)
            @PathVariable UUID id,
            @Valid @RequestBody UpdateBookRequest req
    ) {
        if ((req.digitalDetails() == null) == (req.physicalDetails() == null)) {
            return ResponseEntity.badRequest().build();
        }

        var newBook = switch (req) {
            case UpdateBookRequest(var title, var author, var date, var total, var price, var ignored, var physical)
                    when physical != null -> bookAdminUseCase.updatePhysicalBook(
                    id, title, author, date, price, total,
                    physical.pasteType(), physical.pages(), physical.dedicatory()
            );
            case UpdateBookRequest(var title, var author, var date, var total, var price, var digital, var ignored) ->
                    bookAdminUseCase.updateDigitalBook(
                            id, title, author, date, price, total,
                            digital.sizeMb(), digital.format(), digital.typography()
                    );
        };

        return ResponseEntity.ok(newBook);
    }

    @Operation(
            summary = "Delete a book by ID",
            description = "Permanently removes a book from the library catalog by its unique identifier."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Book deleted successfully", content = @Content),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing Basic Auth credentials", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden - Administrator privileges required", content = @Content),
            @ApiResponse(responseCode = "404", description = "Book not found", content = @Content)
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(
            @Parameter(description = "Unique identifier of the book to delete", example = "550e8400-e29b-41d4-a716-446655440000", required = true)
            @PathVariable UUID id
    ) {
        bookAdminUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}