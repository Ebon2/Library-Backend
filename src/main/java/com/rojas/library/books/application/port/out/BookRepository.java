package com.rojas.library.books.application.port.out;

import com.rojas.library.books.domain.Book;
import lombok.NonNull;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BookRepository {
    List<Book> getAll();
    List<Book> findByTitle(@NonNull String title);
    List<Book> findByTitleAndType(@NonNull String title, @NonNull List<String> types);
    List<Book> findByAuthor(@NonNull String author);
    Optional<Book> findById(@NonNull UUID id);

    Book update(@NonNull Book book);
    Book create(@NonNull Book book);

    void delete(@NonNull UUID id);
}
