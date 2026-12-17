package com.rojas.library.books.application.port.in;

import com.rojas.library.books.application.view.BookAdminView;
import com.rojas.library.books.application.view.BookBasicView;
import com.rojas.library.books.domain.DigitalBookType;
import com.rojas.library.books.domain.PasteType;
import lombok.NonNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface BookAdminUseCase {

    List<BookBasicView> findAll();
    BookAdminView findById(@NonNull UUID id);

    BookAdminView updatePhysicalBook(
            @NonNull UUID id,
            @NonNull String title,
            @NonNull String author,
            @NonNull LocalDate publicationDate,
            @NonNull BigDecimal price,
            int totalAccount,
            @NonNull PasteType pasteType,
            int pages,
            @NonNull String dedicatory
    );

    BookAdminView updateDigitalBook(
            @NonNull UUID id,
            @NonNull String title,
            @NonNull String author,
            @NonNull LocalDate publicationDate,
            @NonNull BigDecimal price,
            int totalAccount,
            float sizeMB,
            @NonNull DigitalBookType type,
            @NonNull String typography
    );

    BookAdminView createPhysicalBook(
            @NonNull String title,
            @NonNull String author,
            @NonNull LocalDate publicationDate,
            @NonNull BigDecimal price,
            int totalAccount,
            PasteType pasteType,
            int pages,
            String dedicatory
    );
    BookAdminView createDigital(
            @NonNull String title,
            @NonNull String author,
            @NonNull LocalDate publicationDate,
            @NonNull BigDecimal price,
            int totalAccount,
            float sizeMB,
            @NonNull DigitalBookType type,
            @NonNull String typography
    );

    void delete(@NonNull UUID id);

    void activateNewLoan(@NonNull UUID bookId);

    void returnLoan(@NonNull UUID bookId);
}
