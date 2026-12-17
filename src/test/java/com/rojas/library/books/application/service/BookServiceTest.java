//package com.rojas.library.books.application.service;
//
//import com.rojas.library.books.application.port.out.BookRepository;
//import com.rojas.library.books.application.service.exceptions.BookNotFoundException;
//import com.rojas.library.books.application.service.exceptions.InvalidTypeException;
//import com.rojas.library.books.application.view.BookDetails;
//import com.rojas.library.books.domain.BookHelper;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Nested;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//
//import java.util.List;
//import java.util.Optional;
//import java.util.UUID;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.*;
//
//@ExtendWith(MockitoExtension.class)
//class BookServiceTest {
//    @Mock
//    private BookRepository bookRepository;
//
//    @InjectMocks
//    private BookService bookService;
//
//    private BookHelper bookHelper;
//
//    @BeforeEach
//    void setUp() {
//        bookHelper = new BookHelper();
//    }
//
//    @Nested
//    class FindById {
//        @Test
//        void shouldReturnBookViewWhenBookExists() {
//            var book = bookHelper.createPhysicalBook();
//            when(bookRepository.findById(book.getId()))
//                    .thenReturn(Optional.of(book));
//
//            var result = bookService.findById(book.getId());
//
//            assertNotNull(result);
//            assertEquals(book.getId(), result.id());
//            assertEquals(book.getTitle(), result.title());
//            assertInstanceOf(BookDetails.Physical.class, result.details());
//            verify(bookRepository).findById(book.getId());
//        }
//
//        @Test
//        void shouldThrowBookNotFoundExceptionWhenBookDoesNotExist() {
//            var id = UUID.randomUUID();
//            when(bookRepository.findById(id))
//                    .thenReturn(Optional.empty());
//
//            var ex = assertThrows(BookNotFoundException.class, () -> bookService.findById(id));
//
//            assertNotNull(ex);
//            verify(bookRepository).findById(id);
//        }
//
//        @Test
//        void shouldThrowNullPointerExceptionWhenIdIsNull() {
//            assertThrows(NullPointerException.class, () -> bookService.findById(null));
//        }
//    }
//
//    @Nested
//    class FindByTitle {
//        @Test
//        void shouldReturnListOfBookViewsWhenTitleMatches() {
//            var title = "Clean Code";
//            var physicalBook = bookHelper.setTitle(title).createPhysicalBook();
//            var digitalBook = new BookHelper().setTitle(title).createDigitalBook();
//
//            when(bookRepository.findByTitle(title))
//                    .thenReturn(List.of(physicalBook, digitalBook));
//
//            var result = bookService.findByTitle(title);
//
//            assertEquals(2, result.size());
//            assertEquals(physicalBook.getId(), result.get(0).id());
//            assertInstanceOf(BookDetails.Physical.class, result.get(0).details());
//            assertEquals(digitalBook.getId(), result.get(1).id());
//            assertInstanceOf(BookDetails.Digital.class, result.get(1).details());
//            verify(bookRepository).findByTitle(title);
//        }
//
//        @Test
//        void shouldReturnEmptyListWhenNoBooksFoundByTitle() {
//            var title = "Non Existent Book";
//            when(bookRepository.findByTitle(title))
//                    .thenReturn(List.of());
//
//            var result = bookService.findByTitle(title);
//
//            assertTrue(result.isEmpty());
//            verify(bookRepository).findByTitle(title);
//        }
//
//        @Test
//        void shouldThrowNullPointerExceptionWhenTitleIsNull() {
//            assertThrows(NullPointerException.class, () -> bookService.findByTitle(null));
//        }
//    }
//
//    @Nested
//    class FindByTitleAndType {
//        @Test
//        void shouldReturnListOfBookViewsWhenTitleAndValidTypesProvided() {
//            var title = "Clean Code";
//            var types = List.of("DIG", "physical_book");
//            var digitalBook = bookHelper.setTitle(title).createDigitalBook();
//
//            when(bookRepository.findByTitleAndType(title, types))
//                    .thenReturn(List.of(digitalBook));
//
//            var result = bookService.findByTitleAndType(title, types);
//
//            assertEquals(1, result.size());
//            assertEquals(digitalBook.getId(), result.getFirst().id());
//            verify(bookRepository).findByTitleAndType(title, types);
//        }
//
//        @Test
//        void shouldThrowInvalidTypeExceptionWhenTypeIsInvalid() {
//            var title = "Clean Code";
//            var types = List.of("DIG", "INVALID_TYPE");
//
//            var ex = assertThrows(
//                    InvalidTypeException.class,
//                    () -> bookService.findByTitleAndType(title, types)
//            );
//
//            assertNotNull(ex);
//            verifyNoInteractions(bookRepository);
//        }
//
//        @Test
//        void shouldThrowNullPointerExceptionWhenArgumentsAreNull() {
//            var types = List.of("DIGITAL");
//
//            assertAll(
//                    () -> assertThrows(NullPointerException.class, () -> bookService.findByTitleAndType(null, types)),
//                    () -> assertThrows(NullPointerException.class, () -> bookService.findByTitleAndType("Title", null))
//            );
//        }
//    }
//}