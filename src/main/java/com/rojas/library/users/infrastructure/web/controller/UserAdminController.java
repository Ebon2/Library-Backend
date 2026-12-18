package com.rojas.library.users.infrastructure.web.controller;

import com.rojas.library.users.application.port.in.AdminUserUseCase;
import com.rojas.library.users.application.view.AdminUserView;
import com.rojas.library.users.infrastructure.web.request.SetAdminRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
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

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/admin/users")
@Tag(name = "Admin - Users", description = "Administrative endpoints for managing user accounts and privileges")
@SecurityRequirement(name = "basicAuth")
public class UserAdminController {
    private final AdminUserUseCase adminUserUseCase;

    public UserAdminController(final AdminUserUseCase adminUserUseCase) {
        this.adminUserUseCase = adminUserUseCase;
    }

    @Operation(
            summary = "Get user by ID",
            description = "Retrieves detailed administrative information for a specific user by their unique identifier."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "User retrieved successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = AdminUserView.class)
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing Basic Auth credentials", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden - Administrator privileges required", content = @Content),
            @ApiResponse(responseCode = "404", description = "User not found", content = @Content)
    })
    @GetMapping("/{id}")
    public ResponseEntity<AdminUserView> getUser(
            @Parameter(description = "Unique identifier of the user", example = "550e8400-e29b-41d4-a716-446655440000", required = true)
            @PathVariable UUID id
    ) {
        var user = adminUserUseCase.getUser(id);
        return ResponseEntity.ok(user);
    }

    @Operation(
            summary = "Delete user by ID",
            description = "Permanently removes a user account from the system."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "User deleted successfully", content = @Content),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing Basic Auth credentials", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden - Administrator privileges required", content = @Content),
            @ApiResponse(responseCode = "404", description = "User not found", content = @Content)
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(
            @Parameter(description = "Unique identifier of the user to delete", example = "550e8400-e29b-41d4-a716-446655440000", required = true)
            @PathVariable UUID id
    ) {
        adminUserUseCase.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(
            summary = "Update user administrator status",
            description = "Grants or revokes administrator privileges for a specific user."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "User administrator status updated successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = AdminUserView.class)
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Invalid request payload", content = @Content),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing Basic Auth credentials", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden - Administrator privileges required", content = @Content),
            @ApiResponse(responseCode = "404", description = "User not found", content = @Content)
    })
    @PatchMapping("/{id}")
    public ResponseEntity<AdminUserView> setAdmin(
            @Parameter(description = "Unique identifier of the target user", example = "550e8400-e29b-41d4-a716-446655440000", required = true)
            @PathVariable UUID id,
            @Valid @RequestBody SetAdminRequest isAdmin
    ) {
        var userView = isAdmin.isAdmin()
                ? adminUserUseCase.setAdmin(id)
                : adminUserUseCase.removeAdmin(id);

        return ResponseEntity.ok(userView);
    }

    @Operation(
            summary = "List all registered users",
            description = "Retrieves a complete list of all registered user accounts with administrative metadata."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "List of users retrieved successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            array = @ArraySchema(schema = @Schema(implementation = AdminUserView.class))
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing Basic Auth credentials", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden - Administrator privileges required", content = @Content)
    })
    @GetMapping
    public ResponseEntity<List<AdminUserView>> getAll() {
        var users = adminUserUseCase.getAllUsers();
        return ResponseEntity.ok(users);
    }
}