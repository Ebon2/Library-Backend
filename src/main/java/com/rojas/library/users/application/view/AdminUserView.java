package com.rojas.library.users.application.view;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.NonNull;

import java.util.UUID;

@Schema(description = "Administrative response representation of a user account")
public record AdminUserView(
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
                example = "true",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        boolean isAdmin
) {}