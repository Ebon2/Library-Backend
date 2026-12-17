package com.rojas.library.users.application.view;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.NonNull;

import java.util.UUID;

@Schema(description = "Response representation of a registered user")
public record UserView(
        @Schema(
                description = "Unique identifier of the user",
                example = "550e8400-e29b-41d4-a716-446655440000",
                format = "uuid",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NonNull UUID id,

        @Schema(
                description = "Unique username of the user",
                example = "jrojas_dev",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NonNull String userName,

        @Schema(
                description = "Registered email address of the user",
                example = "juan.rojas@example.com",
                format = "email",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NonNull String email,

        @Schema(
                description = "Indicates whether the user holds administrator privileges",
                example = "false",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        boolean isAdmin
) {
}