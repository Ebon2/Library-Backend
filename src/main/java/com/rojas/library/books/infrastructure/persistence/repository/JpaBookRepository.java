package com.rojas.library.books.infrastructure.persistence.repository;

import com.rojas.library.books.infrastructure.persistence.entity.BookEntity;
import org.jspecify.annotations.NullMarked;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@NullMarked
public interface JpaBookRepository extends JpaRepository<BookEntity, UUID> {

    List<BookEntity> findByTitleContainingIgnoreCase(String title);

    List<BookEntity> findByAuthor(String author);

    @Query("""
        SELECT b FROM BookEntity b
        WHERE (
            (:includePhysical = true AND TYPE(b) = PhysicalBookEntity)
            OR (:includeDigital = true AND TYPE(b) = DigitalBookEntity)
        )
        AND LOWER(b.title) LIKE LOWER(CONCAT('%', :title, '%'))
    """)
    List<BookEntity> findByTypesAndTitle(
            @Param("includePhysical") boolean includePhysical,
            @Param("includeDigital") boolean includeDigital,
            @Param("title") String title
    );
}
