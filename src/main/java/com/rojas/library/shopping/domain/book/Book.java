package com.rojas.library.shopping.domain.book;

import lombok.NonNull;

import java.math.BigDecimal;
import java.util.UUID;

public record Book(
        @NonNull UUID id,
        @NonNull String title,
        @NonNull BigDecimal price,
        @NonNull String bookType
) {}
