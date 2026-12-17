package com.rojas.library.shopping.application.views;

import lombok.NonNull;

import java.math.BigDecimal;
import java.util.UUID;

public record ShoppingItemView(
        @NonNull UUID bookId,
        @NonNull String bookTitle,
        @NonNull BigDecimal bookPrice,
        @NonNull String bookType,
        int quantity
) {
}
