package com.rojas.library.books.infrastructure.persistence.repository;

import com.rojas.library.books.application.port.out.BookRepository;
import com.rojas.library.books.application.service.exception.BookNotFoundException;
import com.rojas.library.books.domain.Book;
import com.rojas.library.books.domain.DigitalBook;
import com.rojas.library.books.domain.PhysicalBook;
import com.rojas.library.books.infrastructure.persistence.entity.BookEntity;
import com.rojas.library.books.infrastructure.persistence.entity.DigitalBookEntity;
import com.rojas.library.books.infrastructure.persistence.entity.PhysicalBookEntity;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.hibernate.Hibernate;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
@RequiredArgsConstructor
public class BookRepositoryImpl implements BookRepository {
    private static final Map<Class<? extends BookEntity>, List<String>> CLASS_LIST_MAP = Map.of(
            PhysicalBookEntity.class, List.of(
                    "PHY", "PHYSICAL", "PHYSICALBOOK", "PHYSICAL_BOOK"
            ),
            DigitalBookEntity.class, List.of(
                    "DIG", "DIGITAL", "DIGITALBOOK", "DIGITAL_BOOK"
            )
    );

    private final JpaBookRepository jpaBookRepository;

    @Override
    public List<Book> getAll() {
        return jpaBookRepository
                .findAll()
                .stream()
                .map(this::entityToBook)
                .toList();
    }

    @Override
    public List<Book> findByTitle(@NonNull String title) {
        return jpaBookRepository
                .findByTitleContainingIgnoreCase(title)
                .stream()
                .map(this::entityToBook)
                .toList();
    }

    @Override
    public List<Book> findByTitleAndType(@NonNull String title, @NonNull List<String> types) {
        if (types.isEmpty()) return Collections.emptyList();

        Set<Class<? extends BookEntity>> uniqueTypes = new LinkedHashSet<>();

        for (String type : types) {
            if (type.isBlank()) continue;
            uniqueTypes.add(this.findEntityClassByString(type));
        }

        if (uniqueTypes.isEmpty()) return Collections.emptyList();

        boolean includePhysical = uniqueTypes.contains(PhysicalBookEntity.class);
        boolean includeDigital = uniqueTypes.contains(DigitalBookEntity.class);

        return jpaBookRepository
                .findByTypesAndTitle(includePhysical, includeDigital, title)
                .stream()
                .map(this::entityToBook)
                .toList();
    }

    @Override
    public List<Book> findByAuthor(@NonNull String author) {
        return jpaBookRepository
                .findByAuthor(author)
                .stream()
                .map(this::entityToBook)
                .toList();
    }

    @Override
    public Optional<Book> findById(@NonNull UUID id) {
        return  jpaBookRepository
                .findById(id)
                .map(this::entityToBook);
    }

    @Override
    public Book update(@NonNull Book book) {
        BookEntity existingEntity = jpaBookRepository.findById(book.getId())
                .orElseThrow(() -> new BookNotFoundException(book.getId()));

        updateEntityFromBook(existingEntity, book);

        BookEntity updatedEntity = jpaBookRepository.save(existingEntity);

        return this.entityToBook(updatedEntity);
    }

    @Override
    public Book create(@NonNull Book book) {
        var newBook = jpaBookRepository.save(this.bookToEntity(book));

        return this.entityToBook(newBook);
    }

    @Override
    public void delete(@NonNull UUID id) {
        jpaBookRepository.deleteById(id);
    }


    private Book entityToBook(BookEntity bookEntity) {
        BookEntity unproxiedEntity = (BookEntity) Hibernate.unproxy(bookEntity);
        return switch (unproxiedEntity){
            case DigitalBookEntity digitalBookEntity -> new DigitalBook(
                    digitalBookEntity.getId(),
                    digitalBookEntity.getTitle(),
                    digitalBookEntity.getAuthor(),
                    digitalBookEntity.getPublicationDate(),
                    digitalBookEntity.getPrice(),
                    digitalBookEntity.getTotalCount(),
                    digitalBookEntity.getActiveLoans(),
                    digitalBookEntity.getSizeMB(),
                    digitalBookEntity.getType(),
                    digitalBookEntity.getTypography()
            );
            case PhysicalBookEntity physicalBookEntity -> new PhysicalBook(
                    physicalBookEntity.getId(),
                    physicalBookEntity.getTitle(),
                    physicalBookEntity.getAuthor(),
                    physicalBookEntity.getPublicationDate(),
                    physicalBookEntity.getPrice(),
                    physicalBookEntity.getTotalCount(),
                    physicalBookEntity.getActiveLoans(),
                    physicalBookEntity.getPasteType(),
                    physicalBookEntity.getPages(),
                    physicalBookEntity.getDedicatory()
            );
            default -> throw new IllegalStateException("Unexpected value: " + bookEntity);
        };
    }

    private BookEntity bookToEntity(Book book) {
        return switch (book){
            case DigitalBook digitalBook -> DigitalBookEntity.builder()
                    .id(digitalBook.getId())
                    .title(digitalBook.getTitle())
                    .author(digitalBook.getAuthor())
                    .publicationDate(digitalBook.getPublicationDate())
                    .totalCount(digitalBook.getTotalCount())
                    .activeLoans(book.getActiveLoans())
                    .price(book.getPrice())
                    .sizeMB(digitalBook.getSizeMB())
                    .type(digitalBook.getType())
                    .typography(digitalBook.getTypography())
                    .build();
            case PhysicalBook physicalBook -> PhysicalBookEntity.builder()
                    .id(physicalBook.getId())
                    .title(physicalBook.getTitle())
                    .author(physicalBook.getAuthor())
                    .publicationDate(physicalBook.getPublicationDate())
                    .totalCount(physicalBook.getTotalCount())
                    .activeLoans(book.getActiveLoans())
                    .price(book.getPrice())
                    .pasteType(physicalBook.getPasteType())
                    .pages(physicalBook.getPages())
                    .dedicatory(physicalBook.getDedicatory())
                    .build();
        };
    }


    private void updateEntityFromBook(BookEntity entity, Book book) {
        entity.setTitle(book.getTitle());
        entity.setAuthor(book.getAuthor());
        entity.setPublicationDate(book.getPublicationDate());
        entity.setTotalCount(book.getTotalCount());
        entity.setPrice(book.getPrice());
        entity.setActiveLoans(book.getActiveLoans());

        if (entity instanceof PhysicalBookEntity physicalEntity && book instanceof PhysicalBook physicalBook) {
            physicalEntity.setPasteType(physicalBook.getPasteType());
            physicalEntity.setPages(physicalBook.getPages());
            physicalEntity.setDedicatory(physicalBook.getDedicatory());
        } else if (entity instanceof DigitalBookEntity digitalEntity && book instanceof DigitalBook digitalBook) {
            digitalEntity.setSizeMB(digitalBook.getSizeMB());
            digitalEntity.setType(digitalBook.getType());
            digitalEntity.setTypography(digitalBook.getTypography());
        }
    }

    private Class<? extends BookEntity> findEntityClassByString(String type) {
        String normalized = type.replaceAll("[\\[\\]\"\\s]", "").toUpperCase();

        return CLASS_LIST_MAP.entrySet().stream()
                .filter(entry -> entry.getValue().contains(normalized))
                .map(Map.Entry::getKey)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Tipo de libro no reconocido: " + type));
    }
}
