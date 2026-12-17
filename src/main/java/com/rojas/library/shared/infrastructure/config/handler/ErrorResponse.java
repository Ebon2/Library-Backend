package com.rojas.library.shared.infrastructure.config.handler;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.Map;

@Schema(description = "Standardized error response payload returned when an API request fails")
public record ErrorResponse(
        @Schema(
                description = "HTTP status code of the error",
                example = "400",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        int status,

        @Schema(
                description = "Short HTTP status reason phrase",
                example = "Bad Request",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        String error,

        @Schema(
                description = "Human-readable description explaining the cause of the error",
                example = "Validation failed for one or more fields",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        String message,

        @Schema(
                description = "Request URI path where the error occurred",
                example = "/api/admin/books",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        String path,

        @Schema(
                description = "UTC timestamp when the error occurred",
                example = "2026-11-22T22:55:00Z",
                format = "date-time",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        Instant timestamp,

        @Schema(
                description = "Map of field-level validation errors (field name to error message), present only on validation failures",
                example = "{\"title\": \"must not be blank\", \"totalAccount\": \"must be greater than or equal to 0\"}",
                requiredMode = Schema.RequiredMode.NOT_REQUIRED
        )
        Map<String, String> validationErrors
) {
    public ErrorResponse(int status, String error, String message, String path) {
        this(status, error, message, path, Instant.now(), null);
    }
}