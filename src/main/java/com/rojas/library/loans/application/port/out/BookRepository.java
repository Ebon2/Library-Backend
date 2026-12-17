package com.rojas.library.loans.application.port.out;

import lombok.NonNull;
import org.springframework.modulith.NamedInterface;

import java.util.UUID;

@NamedInterface("requirements")
public interface BookRepository {
    Book findById(@NonNull UUID bookId);


    record Book(
            UUID id,
            String title
    ) {
    }
}
