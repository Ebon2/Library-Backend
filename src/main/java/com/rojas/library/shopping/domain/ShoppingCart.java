package com.rojas.library.shopping.domain;

import com.rojas.library.shopping.domain.book.Book;
import lombok.Getter;
import lombok.NonNull;

import java.util.*;
import java.util.stream.Collectors;

public class ShoppingCart {
    @Getter
    @NonNull
    private final UUID userId;

    @NonNull
    private final Map<UUID, ShoppingItem> products;

    public ShoppingCart(@NonNull UUID userId, @NonNull Set<ShoppingItem> products) {
        this.userId = userId;
        this.products = products.stream()
                .collect(Collectors.toMap(
                        item -> item.getBook().id(),
                        item -> item,
                        (existent, n) -> n,
                        LinkedHashMap::new
                ));
    }

    public static ShoppingCart newShoppingCar(
            @NonNull UUID userId
    ) {
        return new ShoppingCart(userId, new HashSet<>());
    }

    public void clear() {
        products.clear();
    }

    public void add(Book book, int quantity) {
        this.products.put(book.id(), new ShoppingItem(
                book,
                quantity
        ));
    }

    public @NonNull List<ShoppingItem> getProducts() {
        return new ArrayList<>(products.values());
    }

    public boolean remove(UUID bookId) {
        return this.products.remove(bookId) != null;
    }

    public void updateItems(Map<UUID, Integer> items) {
        if (items.isEmpty()) return;

        if (!items.keySet().containsAll(products.keySet()))
            throw new IllegalArgumentException("Some item is not in the original list");

        items.forEach((bookId, quantity) -> this.products.computeIfPresent(
                bookId, (id, item) -> item.withQuantity(quantity)
        ));
    }

    public boolean isEmpty() {
        return this.products.isEmpty();
    }
}
