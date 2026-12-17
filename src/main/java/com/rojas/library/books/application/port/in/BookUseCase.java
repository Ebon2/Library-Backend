package com.rojas.library.books.application.port.in;

import com.rojas.library.books.application.view.BookBasicView;
import com.rojas.library.books.application.view.BookView;
import lombok.NonNull;

import java.util.List;
import java.util.UUID;

public interface BookUseCase {

    BookView findById(@NonNull UUID id);
    List<BookBasicView> findByTitleAndType(@NonNull String title, @NonNull List<String> types);
    List<BookBasicView> findByTitle(@NonNull String title);
}
