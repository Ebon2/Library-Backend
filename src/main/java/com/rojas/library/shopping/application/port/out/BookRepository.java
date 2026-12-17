package com.rojas.library.shopping.application.port.out;

import com.rojas.library.shopping.domain.book.Book;

import java.util.Optional;
import java.util.UUID;

public interface BookRepository {
    Optional<Book> findById(UUID bookId);
}
