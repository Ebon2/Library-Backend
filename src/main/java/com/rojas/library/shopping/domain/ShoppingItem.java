package com.rojas.library.shopping.domain;

import com.rojas.library.shopping.domain.book.Book;

public final class ShoppingItem {
    private final Book book;
    private final int quantity;

    private ShoppingItem() throws IllegalAccessException {
        throw new IllegalAccessException();
    }

    public ShoppingItem(
            Book book,
            int quantity
    ) {
        this.book = book;
        this.quantity = quantity;
    }

    public ShoppingItem withQuantity(int quantity) {
        return new ShoppingItem(book, quantity);
    }

    public Book getBook() {
        return book;
    }

    public int getQuantity() {
        return quantity;
    }
}
