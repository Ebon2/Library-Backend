package com.rojas.library.loans.infrastructure.web.controller;

import com.rojas.library.loans.application.port.in.LoanAdminUseCase;
import com.rojas.library.loans.application.view.LoanAdminView;
import com.rojas.library.loans.application.view.LoanView;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/admin/loans")
@Tag(name = "Admin - Loans", description = "Administrative endpoints for inspecting and managing all library book loans")
@SecurityRequirement(name = "basicAuth")
public class LoanAdminController {
    private final LoanAdminUseCase loanAdminUseCase;

    public LoanAdminController(final LoanAdminUseCase loanAdminUseCase) {
        this.loanAdminUseCase = loanAdminUseCase;
    }

    @Operation(
            summary = "List all loans",
            description = "Retrieves a complete list of all book loans across all users in the system."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "List of loans retrieved successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            array = @ArraySchema(schema = @Schema(implementation = LoanView.class))
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing Basic Auth credentials", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden - Administrator privileges required", content = @Content)
    })
    @GetMapping
    public ResponseEntity<List<LoanView>> getAllLoans() {
        var loans = loanAdminUseCase.getAllLoans();
        return ResponseEntity.ok(loans);
    }

    @Operation(
            summary = "Get loan administrative details by ID",
            description = "Retrieves full administrative details for a specific loan, including user and book identifiers."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Loan administrative details retrieved successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = LoanAdminView.class)
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing Basic Auth credentials", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden - Administrator privileges required", content = @Content),
            @ApiResponse(responseCode = "404", description = "Loan not found", content = @Content)
    })
    @GetMapping("/{loanId}")
    public ResponseEntity<LoanAdminView> getLoanById(
            @Parameter(description = "Unique identifier of the loan", example = "550e8400-e29b-41d4-a716-446655440000", required = true)
            @PathVariable UUID loanId
    ) {
        var loan = loanAdminUseCase.findById(loanId);
        return ResponseEntity.ok(loan);
    }

    @Operation(
            summary = "Get all loans by username",
            description = "Retrieves all book loans associated with a specific user identified by their username."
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
            @ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing Basic Auth credentials", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden - Administrator privileges required", content = @Content),
            @ApiResponse(responseCode = "404", description = "User not found", content = @Content)
    })
    @GetMapping("/user/{username}")
    public ResponseEntity<List<LoanView>> getAllLoansByUsername(
            @Parameter(description = "Unique username of the member", example = "jrojas_dev", required = true)
            @PathVariable String username
    ) {
        var loans = loanAdminUseCase
                .getAllLoansByUserName(username);

        return ResponseEntity.ok(loans);
    }

    @Operation(
            summary = "Permanently delete a loan by ID",
            description = "Hard-deletes a loan record from the system by its unique identifier."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Loan deleted successfully", content = @Content),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing Basic Auth credentials", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden - Administrator privileges required", content = @Content),
            @ApiResponse(responseCode = "404", description = "Loan not found", content = @Content)
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeLoanById(
            @Parameter(description = "Unique identifier of the loan to delete", example = "550e8400-e29b-41d4-a716-446655440000", required = true)
            @PathVariable UUID id
    ) {
        loanAdminUseCase.deleteLoan(id);

        return ResponseEntity.noContent().build();
    }
}