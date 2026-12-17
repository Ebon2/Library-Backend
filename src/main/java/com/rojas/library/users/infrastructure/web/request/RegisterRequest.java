package com.rojas.library.users.infrastructure.web.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Request payload for registering a new user in the library system")
public record RegisterRequest(
        @Schema(
                description = "Unique username chosen by the user",
                example = "jrojas_dev",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank String userName,

        @Schema(
                description = "Valid email address for account verification and notifications",
                example = "juan.rojas@example.com",
                format = "email",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank @Email String email,

        @Schema(
                description = "Plain-text password for the account",
                example = "Str0ngP@ssw0rd!",
                format = "password",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank String rawPassword
) {
}