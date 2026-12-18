package com.rojas.library.books.application.port.in;

import com.rojas.library.books.application.view.BookBasicView;
import com.rojas.library.books.application.view.BookView;

import java.util.List;
import java.util.UUID;

public interface BookUseCase {

    BookView findById(UUID id);
    List<BookBasicView> findByTitleAndType(String title, List<String> types);
    List<BookBasicView> findByTitle(String title);
}
