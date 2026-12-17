package com.rojas.library.users.infrastructure.web.request;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Request payload for updating a user's administrator privileges")
public record SetAdminRequest(
        @Schema(
                description = "Flag indicating whether administrator privileges should be granted (true) or revoked (false)",
                example = "true",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        boolean isAdmin
) {
}