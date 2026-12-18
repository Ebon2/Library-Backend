package com.rojas.library.shopping.application.views;


import java.math.BigDecimal;
import java.util.UUID;

public record ShoppingItemView(
        UUID bookId,
        String bookTitle,
        BigDecimal bookPrice,
        String bookType,
        int quantity
) {
}
