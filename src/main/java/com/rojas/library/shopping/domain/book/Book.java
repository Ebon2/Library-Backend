package com.rojas.library.shopping.domain.book;


import java.math.BigDecimal;
import java.util.UUID;

public record Book(
        UUID id,
        String title,
        BigDecimal price,
        String bookType
) {}
