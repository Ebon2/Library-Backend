package com.rojas.library.shopping.application.views;


import java.util.List;
import java.util.UUID;

public record CartView(

        UUID userId,

        List<ShoppingItemView> products
) {
}
