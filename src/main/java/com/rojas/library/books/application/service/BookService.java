package com.rojas.library.books.application.service;

import com.rojas.library.books.application.service.exception.BookNotFoundException;
import com.rojas.library.books.application.service.exception.InvalidTypeException;
import com.rojas.library.books.application.view.BookBasicView;
import com.rojas.library.books.application.view.BookDetails;
import com.rojas.library.books.application.view.BookView;
import com.rojas.library.books.application.port.out.BookRepository;
import com.rojas.library.books.application.port.in.BookUseCase;
import com.rojas.library.books.domain.Book;
import com.rojas.library.books.domain.DigitalBook;
import com.rojas.library.books.domain.PhysicalBook;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class BookService implements BookUseCase {
    private final List<String> VALID_TYPES = List.of(
            "DIG", "DIGITAL", "DIGITALBOOK", "DIGITAL_BOOK",
            "PHY", "PHYSICAL", "PHYSICALBOOK", "PHYSICAL_BOOK"
    );

    public BookService(final BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    private final BookRepository bookRepository;

    @Override
    public BookView findById(UUID id) {
        return bookRepository
                .findById(id)
                .map(this::toView)
                .orElseThrow(() -> new BookNotFoundException(id));
    }

    @Override
    public List<BookBasicView> findByTitleAndType(String title, List<String> types) {
        types.forEach(type -> {
            if (!VALID_TYPES.contains(type.toUpperCase()))
                throw new InvalidTypeException(type);
        });

        return bookRepository
                .findByTitleAndType(title, types)
                .stream()
                .map(this::toBasicView)
                .toList();
    }

    @Override
    public List<BookBasicView> findByTitle(String title) {
        return bookRepository
                .findByTitle(title)
                .stream()
                .map(this::toBasicView)
                .toList();
    }

    private BookView toView(Book book) {
        return switch (book) {
            case DigitalBook digitalBook -> new BookView(
                    book.getId(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getPublicationDate(),
                    book.availableItems(),
                    book.getPrice(),
                    null,
                    new BookDetails.Digital(
                            digitalBook.getSizeMB(),
                            digitalBook.getType(),
                            digitalBook.getTypography()
                    )
            );
            case PhysicalBook physicalBook -> new BookView(
                    book.getId(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getPublicationDate(),
                    book.availableItems(),
                    book.getPrice(),
                    new BookDetails.Physical(
                            physicalBook.getPasteType(),
                            physicalBook.getPages(),
                            physicalBook.getDedicatory()
                    ), null
            );
        };
    }

    private BookBasicView toBasicView(Book book) {
        return new BookBasicView(
                book.getId(),
                book.getTitle(),
                book.getAuthor()
        );
    }
}
