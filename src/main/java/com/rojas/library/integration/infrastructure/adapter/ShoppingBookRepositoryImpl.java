package com.rojas.library.integration.infrastructure.adapter;

import com.rojas.library.books.application.port.in.BookAdminUseCase;
import com.rojas.library.books.application.view.BookAdminView;
import com.rojas.library.shopping.application.port.out.BookRepository;
import com.rojas.library.shopping.domain.book.Book;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ShoppingBookRepositoryImpl implements BookRepository {
    private final BookAdminUseCase  bookAdminUseCase;

    @Override
    public Optional<Book> findById(UUID bookId) {
        try {
            var book = bookAdminUseCase
                    .findById(bookId);

            return this.map(book);
        } catch (RuntimeException e) {
            return Optional.empty();
        }
    }

    private Optional<Book> map(BookAdminView book) {
        return Optional.of(
                new Book(
                        book.id(),
                        book.title(),
                        book.price(),
                        (book.digitalDetails() != null)
                                ? "DIGITAL"
                                : "PHYSICAL"
                )
        );
    }
}
