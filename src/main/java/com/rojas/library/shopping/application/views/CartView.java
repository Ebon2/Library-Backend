package com.rojas.library.shopping.application.views;

import lombok.NonNull;

import java.util.List;
import java.util.UUID;

public record CartView(

        @NonNull
        UUID userId,

        @NonNull
        List<ShoppingItemView> products
) {
}
