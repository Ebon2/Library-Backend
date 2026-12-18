package com.rojas.library.integration.infrastructure.adapter;

import com.rojas.library.books.application.port.in.BookAdminUseCase;
import com.rojas.library.loans.application.port.out.BookRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class LoanBookRepositoryAdapter implements BookRepository {
    private final BookAdminUseCase bookAdminUseCase;

    public LoanBookRepositoryAdapter(final BookAdminUseCase bookAdminUseCase) {
        this.bookAdminUseCase = bookAdminUseCase;
    }

    @Override
    public Book findById(UUID bookId) {
        var book = bookAdminUseCase.findById(bookId);
        return new BookRepository.Book(
                bookId,
                book.title()
        );
    }
}
