package com.rojas.library.books.application.port.out;

import com.rojas.library.books.domain.Book;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BookRepository {
    List<Book> getAll();
    List<Book> findByTitle(String title);
    List<Book> findByTitleAndType(String title, List<String> types);
    List<Book> findByAuthor(String author);
    Optional<Book> findById(UUID id);

    Book update(Book book);
    Book create(Book book);

    void delete(UUID id);
}
