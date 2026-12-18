package com.rojas.library.loans.application.port.out;

import org.springframework.modulith.NamedInterface;

import java.util.UUID;

@NamedInterface("requirements")
public interface BookRepository {
    Book findById(UUID bookId);


    record Book(
            UUID id,
            String title
    ) {
    }
}
