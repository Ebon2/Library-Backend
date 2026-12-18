package com.rojas.library.books.application.service;

import com.rojas.library.books.application.view.BookAdminView;
import com.rojas.library.books.application.view.BookBasicView;
import com.rojas.library.books.application.view.BookDetails;
import com.rojas.library.books.application.port.out.BookRepository;
import com.rojas.library.books.application.port.in.BookAdminUseCase;
import com.rojas.library.books.application.service.exception.BookNotFoundException;
import com.rojas.library.books.domain.*;
import com.rojas.library.books.domain.events.BookEvents;
import com.rojas.library.books.domain.events.BookUpdatedEvent;
import com.rojas.library.books.infrastructure.persistence.entity.BookEntity;
import com.rojas.library.users.application.port.in.UserAuthUseCase;
import lombok.AllArgsConstructor;
import lombok.NonNull;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@Transactional
@AllArgsConstructor
public class BookAdminService implements BookAdminUseCase {
    private final BookRepository bookRepository;
    private final UserAuthUseCase userAuthUseCase;
    private final ApplicationEventPublisher publisher;
    
    @Override
    @Transactional(readOnly = true)
    public List<BookBasicView> findAll() {
        userAuthUseCase.requireCurrentAdmin();
        return bookRepository
                .getAll()
                .stream()
                .map(this::toBasicView)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public BookAdminView findById(@NonNull UUID id) {
        userAuthUseCase.requireCurrentAdmin();
        return bookRepository
                .findById(id)
                .map(this::toAdminView)
                .orElseThrow(() -> new BookNotFoundException(id));
    }

    @Override
    public BookAdminView updatePhysicalBook(
            @NonNull UUID id,
            @NonNull String title,
            @NonNull String author,
            @NonNull LocalDate publicationDate,
            @NonNull BigDecimal price,
            int totalAccount,
            @NonNull PasteType pasteType,
            int pages,
            @NonNull String dedicatory
    ) {
        var existing = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));

        userAuthUseCase.requireCurrentAdmin();
        var book = new PhysicalBook(
                id,
                title,
                author,
                publicationDate,
                price,
                totalAccount,
                existing.getActiveLoans(),
                pasteType,
                pages,
                dedicatory
        );
        var bookUpdated = bookRepository.update(book);

        publisher.publishEvent(BookEvents.updateEvent(
                userAuthUseCase.getCurrentUserId(),
                userAuthUseCase.getCurrentUserName(),
                id,
                "PHYSICAL",
                Map.of(
                        "title", title,
                        "author", author,
                        "publicationDate",  publicationDate,
                        "totalAccount", totalAccount,
                        "pasteType", pasteType,
                        "pages", pages,
                        "dedicatory", dedicatory
                )
        ));

        return this.toAdminView(bookUpdated);
    }

    @Override
    public BookAdminView updateDigitalBook(
            @NonNull UUID id,
            @NonNull String title,
            @NonNull String author,
            @NonNull LocalDate publicationDate,
            @NonNull BigDecimal price,
            int totalAccount,
            float sizeMB,
            @NonNull DigitalBookType type,
            @NonNull String typography
    ) {
        userAuthUseCase.requireCurrentAdmin();

        var existing = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));

        var book = new DigitalBook(
                id,
                title,
                author,
                publicationDate,
                price,
                totalAccount,
                existing.getActiveLoans(),
                sizeMB,
                type,
                typography
        );


        var bookUpdated = bookRepository.update(book);

        publisher.publishEvent(BookEvents.updateEvent(
                userAuthUseCase.getCurrentUserId(),
                userAuthUseCase.getCurrentUserName(),
                id,
                "DIGITAL",
                Map.of(
                        "title", title,
                        "author", author,
                        "publicationDate",  publicationDate,
                        "totalAccount", totalAccount,
                        "sizeMB", sizeMB,
                        "type", type,
                        "typography", typography
                )
        ));

        return this.toAdminView(bookUpdated);    }

    @Override
    public BookAdminView createPhysicalBook(
            @NonNull String title,
            @NonNull String author,
            @NonNull LocalDate publicationDate,
            @NonNull BigDecimal price,
            int totalAccount,
            PasteType pasteType,
            int pages,
            String dedicatory
    ) {
        userAuthUseCase.requireCurrentAdmin();
        var book = PhysicalBook.newBook(
                title, author, publicationDate, price, totalAccount, pasteType, pages, dedicatory
        );

        var savedBook = bookRepository.create(book);

        publisher.publishEvent(BookEvents.createEvent(
                userAuthUseCase.getCurrentUserId(),
                userAuthUseCase.getCurrentUserName(),
                savedBook.getId(),
                title,
                "PHYSICAL"
        ));

        return this.toAdminView(savedBook);
    }

    @Override
    public BookAdminView createDigital(
            @NonNull String title,
            @NonNull String author,
            @NonNull LocalDate publicationDate,
            @NonNull BigDecimal price,
            int totalAccount,
            float sizeMB,
            @NonNull DigitalBookType type,
            @NonNull String typography
    ) {
        userAuthUseCase.requireCurrentAdmin();
        var book = DigitalBook.newBook(
                title, author, publicationDate, price, totalAccount, sizeMB, type, typography
        );

        var savedBook = bookRepository.create(book);

        publisher.publishEvent(BookEvents.createEvent(
                userAuthUseCase.getCurrentUserId(),
                userAuthUseCase.getCurrentUserName(),
                savedBook.getId(),
                title,
                "PHYSICAL"
        ));

        return this.toAdminView(savedBook);
    }

    @Override
    public void delete(@NonNull UUID id) {
        userAuthUseCase.requireCurrentAdmin();
        bookRepository.delete(id);
        publisher.publishEvent(BookEvents.deleteEvent(
                userAuthUseCase.getCurrentUserId(),
                userAuthUseCase.getCurrentUserName(),
                id
        ));
    }

    @Override
    public void activateNewLoan(@NonNull UUID bookId) {
        var book = bookRepository
                .findById(bookId)
                .orElseThrow(() -> new BookNotFoundException(bookId));

        book.activateNewLoan();


        publisher.publishEvent(BookEvents.updateEvent(
                null,
                "SYSTEM",
                bookId,
                "ANY",
                Map.of("activeLoans", book.getActiveLoans())
        ));

        bookRepository.update(book);
    }

    @Override
    public void returnLoan(@NonNull UUID bookId) {
        var book =  bookRepository
                .findById(bookId)
                .orElseThrow(() -> new BookNotFoundException(bookId));

        book.returnBook();

        publisher.publishEvent(BookEvents.updateEvent(
                null,
                "SYSTEM",
                bookId,
                "ANY",
                Map.of("activeLoans", book.getActiveLoans())
        ));

        bookRepository.update(book);
    }

    private BookAdminView toAdminView(Book book) {
        return switch (book) {
            case PhysicalBook physicalBook -> new BookAdminView(
                    book.getId(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getPublicationDate(),
                    book.getTotalCount(),
                    book.getPrice(),
                    book.getActiveLoans(),
                    book.availableItems(),
                    new BookDetails.Physical(
                            physicalBook.getPasteType(),
                            physicalBook.getPages(),
                            physicalBook.getDedicatory()
                    ),
                    null
            );
            case DigitalBook digitalBook -> new BookAdminView(
                    book.getId(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getPublicationDate(),
                    book.getTotalCount(),
                    book.getPrice(),
                    book.getActiveLoans(),
                    book.availableItems(),
                    null,
                    new BookDetails.Digital(
                            digitalBook.getSizeMB(),
                            digitalBook.getType(),
                            digitalBook.getTypography()
                    )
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
