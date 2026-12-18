package com.rojas.library.books.application.port.in;

import com.rojas.library.books.application.view.BookAdminView;
import com.rojas.library.books.application.view.BookBasicView;
import com.rojas.library.books.domain.DigitalBookType;
import com.rojas.library.books.domain.PasteType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface BookAdminUseCase {

    List<BookBasicView> findAll();
    BookAdminView findById(UUID id);

    BookAdminView updatePhysicalBook(
            UUID id,
            String title,
            String author,
            LocalDate publicationDate,
            BigDecimal price,
            int totalAccount,
            PasteType pasteType,
            int pages,
            String dedicatory
    );

    BookAdminView updateDigitalBook(
            UUID id,
            String title,
            String author,
            LocalDate publicationDate,
            BigDecimal price,
            int totalAccount,
            float sizeMB,
            DigitalBookType type,
            String typography
    );

    BookAdminView createPhysicalBook(
            String title,
            String author,
            LocalDate publicationDate,
            BigDecimal price,
            int totalAccount,
            PasteType pasteType,
            int pages,
            String dedicatory
    );
    BookAdminView createDigital(
            String title,
            String author,
            LocalDate publicationDate,
            BigDecimal price,
            int totalAccount,
            float sizeMB,
            DigitalBookType type,
            String typography
    );

    void delete(UUID id);

    void activateNewLoan(UUID bookId);

    void returnLoan(UUID bookId);
}
