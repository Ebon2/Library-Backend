package com.rojas.library.users.infrastructure.web.controller;

import com.rojas.library.shared.infrastructure.security.CustomUserDetails;
import com.rojas.library.users.application.port.in.UserUseCase;
import com.rojas.library.users.application.view.UserView;
import com.rojas.library.users.infrastructure.web.request.RegisterRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/users")
@Tag(name = "Users", description = "Endpoints for user registration and authenticated profile retrieval")
public class UserController {
    private final UserUseCase userUseCase;

    public UserController(final UserUseCase userUseCase) {
        this.userUseCase = userUseCase;
    }

    @Operation(
            summary = "Get current authenticated user profile",
            description = "Retrieves the profile details of the currently authenticated user based on their security credentials.",
            security = @SecurityRequirement(name = "basicAuth")
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Authenticated user profile retrieved successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = UserView.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized - Missing or invalid authentication credentials",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "User profile not found",
                    content = @Content
            )
    })
    @GetMapping("/me")
    public ResponseEntity<UserView> login(@AuthenticationPrincipal CustomUserDetails req) {
        var auth = userUseCase.getByUserName(req.getUsername());
        return ResponseEntity.ok(auth);
    }

    @Operation(
            summary = "Register a new user",
            description = "Creates a new user account in the library system with standard user privileges."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "User registered successfully",
                    headers = @Header(
                            name = "Location",
                            description = "URI to retrieve the newly created user's profile",
                            schema = @Schema(type = "string", format = "uri")
                    ),
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = UserView.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request payload or validation constraint violated",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Conflict - Username or email address is already registered",
                    content = @Content
            )
    })
    @PostMapping
    public ResponseEntity<UserView> register(
            @Valid @RequestBody RegisterRequest req
    ) {
        var newUser = userUseCase.register(req.userName(), req.email(), req.rawPassword());

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/me")
                .build()
                .toUri();

        return ResponseEntity.created(location).body(newUser);
    }
}