package com.rojas.library.shopping.application.mapper;

import com.rojas.library.shopping.application.views.CartView;
import com.rojas.library.shopping.application.views.ShoppingItemView;
import com.rojas.library.shopping.domain.ShoppingCart;
import com.rojas.library.shopping.domain.ShoppingItem;
import org.springframework.stereotype.Component;

@Component
public class CartMapper {

    public CartView cartToView(ShoppingCart shoppingCar) {
        return new CartView(
                shoppingCar.getUserId(),
                shoppingCar.getProducts()
                        .stream()
                        .map(this::itemToView)
                        .toList()
        );
    }

    private ShoppingItemView itemToView(ShoppingItem shoppingItem) {
        return new ShoppingItemView(
                shoppingItem.getBook().id(),
                shoppingItem.getBook().title(),
                shoppingItem.getBook().price(),
                shoppingItem.getBook().bookType(),
                shoppingItem.getQuantity()
        );
    }
}
