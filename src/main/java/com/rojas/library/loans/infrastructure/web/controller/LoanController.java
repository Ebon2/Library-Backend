package com.rojas.library.loans.infrastructure.web.controller;

import com.rojas.library.loans.application.port.in.LoanUseCase;
import com.rojas.library.loans.application.view.LoanView;
import com.rojas.library.loans.infrastructure.web.request.CreateLoanRequest;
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
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/loans")
@Tag(name = "Loans", description = "Endpoints for users to request, view, return, and cancel book loans")
@SecurityRequirement(name = "basicAuth")
public class LoanController {
    private final LoanUseCase loanUseCase;

    public LoanController(final LoanUseCase loanUseCase) {
        this.loanUseCase = loanUseCase;
    }

    @Operation(
            summary = "Create a new book loan",
            description = "Registers a new book loan for the currently authenticated user if copies are available."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Loan created successfully",
                    headers = @Header(
                            name = "Location",
                            description = "URI of the newly created loan resource",
                            schema = @Schema(type = "string", format = "uri")
                    ),
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = LoanView.class)
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Invalid request payload or book unavailable for loan", content = @Content),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing Basic Auth credentials", content = @Content),
            @ApiResponse(responseCode = "404", description = "Book not found", content = @Content)
    })
    @PostMapping
    public ResponseEntity<LoanView> createLoan(
            @Valid @RequestBody CreateLoanRequest req
    ) {
        var loan = loanUseCase.createLoan(req.bookId());

        URI url = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(loan.id())
                .toUri();

        return ResponseEntity.created(url).body(loan);
    }

    @Operation(
            summary = "Cancel or soft-delete a loan",
            description = "Marks an existing loan as cancelled/deleted by its unique identifier."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Loan cancelled/deleted successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = LoanView.class)
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Loan cannot be cancelled in its current state", content = @Content),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing Basic Auth credentials", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden - User does not own this loan", content = @Content),
            @ApiResponse(responseCode = "404", description = "Loan not found", content = @Content)
    })
    @PatchMapping("/delete/{loanId}")
    public ResponseEntity<LoanView> deleteLoanById(
            @Parameter(description = "Unique identifier of the loan to cancel/delete", example = "550e8400-e29b-41d4-a716-446655440000", required = true)
            @PathVariable UUID loanId
    ) {
        var loan = loanUseCase.deleteLoan(loanId);

        return ResponseEntity.ok(loan);
    }

    @Operation(
            summary = "Get current user's loans",
            description = "Retrieves all book loans associated with the currently authenticated user."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "User loans retrieved successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            array = @ArraySchema(schema = @Schema(implementation = LoanView.class))
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing Basic Auth credentials", content = @Content)
    })
    @GetMapping("/my-loans")
    public ResponseEntity<List<LoanView>> getMyLoans() {
        var loans = loanUseCase.getLoansByUserId();

        return ResponseEntity.ok(loans);
    }

    @Operation(
            summary = "Return a borrowed book",
            description = "Updates the status of an active loan to returned and restores book inventory availability."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Book returned and loan updated successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = LoanView.class)
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Loan is not in an active returnable state", content = @Content),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing Basic Auth credentials", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden - User does not own this loan", content = @Content),
            @ApiResponse(responseCode = "404", description = "Loan not found", content = @Content)
    })
    @PatchMapping("/return/{id}")
    public ResponseEntity<LoanView> returnLoan(
            @Parameter(description = "Unique identifier of the loan being returned", example = "550e8400-e29b-41d4-a716-446655440000", required = true)
            @PathVariable UUID id
    ) {
        var result = loanUseCase.returnLoan(id);
        return ResponseEntity.ok(result);
    }

    @Operation(
            summary = "Get loan details by ID",
            description = "Retrieves detailed information for a specific loan by its unique identifier."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Loan details retrieved successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = LoanView.class)
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing Basic Auth credentials", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden - User does not have access to this loan", content = @Content),
            @ApiResponse(responseCode = "404", description = "Loan not found", content = @Content)
    })
    @GetMapping("/{id}")
    public ResponseEntity<LoanView> getDetails(
            @Parameter(description = "Unique identifier of the loan", example = "550e8400-e29b-41d4-a716-446655440000", required = true)
            @PathVariable UUID id
    ) {
        var result = loanUseCase.getLoanById(id);
        return ResponseEntity.ok(result);
    }
}