//package com.rojas.library.books.application.service;
//
//import com.rojas.library.books.application.port.out.BookRepository;
//import com.rojas.library.books.application.service.exceptions.BookNotFoundException;
//import com.rojas.library.books.application.view.BookDetails;
//import com.rojas.library.books.domain.*;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Nested;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//
//import java.time.LocalDate;
//import java.util.List;
//import java.util.Optional;
//import java.util.UUID;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.*;
//
//@ExtendWith(MockitoExtension.class)
//class BookAdminServiceTest {
//
//    @Mock
//    private BookRepository bookRepository;
//
//    @InjectMocks
//    private BookAdminService bookAdminService;
//
//    private BookHelper bookHelper;
//
//    @BeforeEach
//    void setUp() {
//        bookHelper = new BookHelper();
//    }
//
//    @Nested
//    class FindAll {
//        @Test
//        void shouldReturnListOfBookAdminViews() {
//            var physicalBook = new BookHelper().createPhysicalBook();
//            var digitalBook = new BookHelper().createDigitalBook();
//
//            when(bookRepository.getAll())
//                    .thenReturn(List.of(physicalBook, digitalBook));
//
//            var result = bookAdminService.findAll();
//
//            assertEquals(2, result.size());
//            assertEquals(physicalBook.getId(), result.get(0).id());
//            assertInstanceOf(BookDetails.Physical.class, result.get(0));
//            assertEquals(digitalBook.getId(), result.get(1).id());
//            assertInstanceOf(BookDetails.Digital.class, result.get(1));
//            verify(bookRepository).getAll();
//        }
//
//        @Test
//        void shouldReturnEmptyListWhenNoBooksExist() {
//            when(bookRepository.getAll())
//                    .thenReturn(List.of());
//
//            var result = bookAdminService.findAll();
//
//            assertTrue(result.isEmpty());
//            verify(bookRepository).getAll();
//        }
//    }
//
//    @Nested
//    class FindById {
//        @Test
//        void shouldReturnBookAdminViewWhenBookExists() {
//            var book = bookHelper.createPhysicalBook();
//            when(bookRepository.findById(book.getId()))
//                    .thenReturn(Optional.of(book));
//
//            var result = bookAdminService.findById(book.getId());
//
//            assertNotNull(result);
//            assertEquals(book.getId(), result.id());
//            assertEquals(book.getTitle(), result.title());
//            verify(bookRepository).findById(book.getId());
//        }
//
//        @Test
//        void shouldThrowBookNotFoundExceptionWhenBookDoesNotExist() {
//            var id = UUID.randomUUID();
//            when(bookRepository.findById(id))
//                    .thenReturn(Optional.empty());
//
//            var ex = assertThrows(BookNotFoundException.class, () -> bookAdminService.findById(id));
//
//            assertNotNull(ex);
//            verify(bookRepository).findById(id);
//        }
//
//        @Test
//        void shouldThrowNullPointerExceptionWhenIdIsNull() {
//            assertThrows(NullPointerException.class, () -> bookAdminService.findById(null));
//        }
//    }
//
//    @Nested
//    class CreatePhysicalBook {
//        @Test
//        void shouldCreateAndReturnPhysicalBookAdminView() {
//            var title = "Clean Code";
//            var author = "Robert C. Martin";
//            var date = LocalDate.now();
//            int totalAccount = 5;
//            var pasteType = PasteType.HARD;
//            int pages = 464;
//            var dedicatory = "For clean coders";
//
//            var savedBook = bookHelper
//                    .setTitle(title)
//                    .setAuthor(author)
//                    .setPublicationDate(date)
//                    .setTotalAccount(totalAccount)
//                    .setPasteType(pasteType)
//                    .setPages(pages)
//                    .setDedicatory(dedicatory)
//                    .createPhysicalBook();
//
//            when(bookRepository.create(any(PhysicalBook.class)))
//                    .thenReturn(savedBook);
//
//            var result = bookAdminService.createPhysicalBook(
//                    title, author, date, totalAccount, pasteType, pages, dedicatory
//            );
//
//            assertNotNull(result);
//            assertEquals(title, result.title());
//            assertInstanceOf(BookDetails.Physical.class, result.details());
//            verify(bookRepository).create(any(PhysicalBook.class));
//        }
//
//        @Test
//        void shouldThrowNullPointerExceptionWhenRequiredArgumentsAreNull() {
//            var date = LocalDate.now();
//
//            assertAll(
//                    () -> assertThrows(NullPointerException.class, () -> bookAdminService.createPhysicalBook(null, "Author", date, 1, PasteType.HARD, 100, "Dedicatory")),
//                    () -> assertThrows(NullPointerException.class, () -> bookAdminService.createPhysicalBook("Title", null, date, 1, PasteType.HARD, 100, "Dedicatory")),
//                    () -> assertThrows(NullPointerException.class, () -> bookAdminService.createPhysicalBook("Title", "Author", null, 1, PasteType.HARD, 100, "Dedicatory"))
//            );
//        }
//    }
//
//    @Nested
//    class CreateDigitalBook {
//        @Test
//        void shouldCreateAndReturnDigitalBookAdminView() {
//            var title = "Domain-Driven Design";
//            var author = "Eric Evans";
//            var date = LocalDate.now();
//            int totalAccount = 10;
//            float sizeMB = 15.5f;
//            var type = DigitalBookType.PDF;
//            var typography = "Roboto";
//
//            var savedBook = bookHelper
//                    .setTitle(title)
//                    .setAuthor(author)
//                    .setPublicationDate(date)
//                    .setTotalAccount(totalAccount)
//                    .setSizeMb(sizeMB)
//                    .setType(type)
//                    .setTypography(typography)
//                    .createDigitalBook();
//
//            when(bookRepository.create(any(DigitalBook.class)))
//                    .thenReturn(savedBook);
//
//            var result = bookAdminService.createDigital(
//                    title, author, date, totalAccount, sizeMB, type, typography
//            );
//
//            assertNotNull(result);
//            assertEquals(title, result.title());
//            assertInstanceOf(BookDetails.Digital.class, result.details());
//            verify(bookRepository).create(any(DigitalBook.class));
//        }
//
//        @Test
//        void shouldThrowNullPointerExceptionWhenRequiredArgumentsAreNull() {
//            var date = LocalDate.now();
//
//            assertAll(
//                    () -> assertThrows(NullPointerException.class, () -> bookAdminService.createDigital(null, "Author", date, 1, 10.0f, DigitalBookType.PDF, "Arial")),
//                    () -> assertThrows(NullPointerException.class, () -> bookAdminService.createDigital("Title", null, date, 1, 10.0f, DigitalBookType.PDF, "Arial")),
//                    () -> assertThrows(NullPointerException.class, () -> bookAdminService.createDigital("Title", "Author", null, 1, 10.0f, DigitalBookType.PDF, "Arial")),
//                    () -> assertThrows(NullPointerException.class, () -> bookAdminService.createDigital("Title", "Author", date, 1, 10.0f, null, "Arial")),
//                    () -> assertThrows(NullPointerException.class, () -> bookAdminService.createDigital("Title", "Author", date, 1, 10.0f, DigitalBookType.PDF, null))
//            );
//        }
//    }
//
//    @Nested
//    class UpdatePhysicalBook {
//        @Test
//        void shouldUpdateAndReturnPhysicalBookAdminView() {
//            var id = UUID.randomUUID();
//            var title = "Updated Title";
//            var author = "Updated Author";
//            var date = LocalDate.now();
//            int totalAccount = 3;
//            var pasteType = PasteType.SOFT;
//            int pages = 200;
//            var dedicatory = "Updated Dedicatory";
//
//            var updatedBook = bookHelper
//                    .setId(id)
//                    .setTitle(title)
//                    .setAuthor(author)
//                    .setPublicationDate(date)
//                    .setTotalAccount(totalAccount)
//                    .setPasteType(pasteType)
//                    .setPages(pages)
//                    .setDedicatory(dedicatory)
//                    .createPhysicalBook();
//
//            when(bookRepository.update(any(PhysicalBook.class)))
//                    .thenReturn(updatedBook);
//
//            var result = bookAdminService.updatePhysicalBook(
//                    id, title, author, date, totalAccount, pasteType, pages, dedicatory
//            );
//
//            assertNotNull(result);
//            assertEquals(id, result.id());
//            assertEquals(title, result.title());
//            assertInstanceOf(BookDetails.Physical.class, result.details());
//            verify(bookRepository).update(any(PhysicalBook.class));
//        }
//
//        @Test
//        void shouldThrowNullPointerExceptionWhenRequiredArgumentsAreNull() {
//            var id = UUID.randomUUID();
//            var date = LocalDate.now();
//
//            assertAll(
//                    () -> assertThrows(NullPointerException.class, () -> bookAdminService.updatePhysicalBook(null, "Title", "Author", date, 1, PasteType.HARD, 100, "Dedication")),
//                    () -> assertThrows(NullPointerException.class, () -> bookAdminService.updatePhysicalBook(id, null, "Author", date, 1, PasteType.HARD, 100, "Dedication")),
//                    () -> assertThrows(NullPointerException.class, () -> bookAdminService.updatePhysicalBook(id, "Title", null, date, 1, PasteType.HARD, 100, "Dedication")),
//                    () -> assertThrows(NullPointerException.class, () -> bookAdminService.updatePhysicalBook(id, "Title", "Author", null, 1, PasteType.HARD, 100, "Dedication")),
//                    () -> assertThrows(NullPointerException.class, () -> bookAdminService.updatePhysicalBook(id, "Title", "Author", date, 1, null, 100, "Dedication")),
//                    () -> assertThrows(NullPointerException.class, () -> bookAdminService.updatePhysicalBook(id, "Title", "Author", date, 1, PasteType.HARD, 100, null))
//            );
//        }
//    }
//
//    @Nested
//    class UpdateDigitalBook {
//        @Test
//        void shouldUpdateAndReturnDigitalBookAdminView() {
//            var id = UUID.randomUUID();
//            var title = "Updated Title";
//            var author = "Updated Author";
//            var date = LocalDate.now();
//            int totalAccount = 3;
//            float sizeMB = 5.0f;
//            var type = DigitalBookType.EPUB;
//            var typography = "Verdana";
//
//            var updatedBook = bookHelper
//                    .setId(id)
//                    .setTitle(title)
//                    .setAuthor(author)
//                    .setPublicationDate(date)
//                    .setTotalAccount(totalAccount)
//                    .setSizeMb(sizeMB)
//                    .setType(type)
//                    .setTypography(typography)
//                    .createDigitalBook();
//
//            when(bookRepository.update(any(DigitalBook.class)))
//                    .thenReturn(updatedBook);
//
//            var result = bookAdminService.updateDigitalBook(
//                    id, title, author, date, totalAccount, sizeMB, type, typography
//            );
//
//            assertNotNull(result);
//            assertEquals(id, result.id());
//            assertEquals(title, result.title());
//            assertInstanceOf(BookDetails.Digital.class, result.details());
//            verify(bookRepository).update(any(DigitalBook.class));
//        }
//
//        @Test
//        void shouldThrowNullPointerExceptionWhenRequiredArgumentsAreNull() {
//            var id = UUID.randomUUID();
//            var date = LocalDate.now();
//
//            assertAll(
//                    () -> assertThrows(NullPointerException.class, () -> bookAdminService.updateDigitalBook(null, "Title", "Author", date, 1, 5.0f, DigitalBookType.EPUB, "Arial")),
//                    () -> assertThrows(NullPointerException.class, () -> bookAdminService.updateDigitalBook(id, null, "Author", date, 1, 5.0f, DigitalBookType.EPUB, "Arial")),
//                    () -> assertThrows(NullPointerException.class, () -> bookAdminService.updateDigitalBook(id, "Title", null, date, 1, 5.0f, DigitalBookType.EPUB, "Arial")),
//                    () -> assertThrows(NullPointerException.class, () -> bookAdminService.updateDigitalBook(id, "Title", "Author", null, 1, 5.0f, DigitalBookType.EPUB, "Arial")),
//                    () -> assertThrows(NullPointerException.class, () -> bookAdminService.updateDigitalBook(id, "Title", "Author", date, 1, 5.0f, null, "Arial")),
//                    () -> assertThrows(NullPointerException.class, () -> bookAdminService.updateDigitalBook(id, "Title", "Author", date, 1, 5.0f, DigitalBookType.EPUB, null))
//            );
//        }
//    }
//
//    @Nested
//    class Delete {
//        @Test
//        void shouldDeleteBookSuccessfully() {
//            var id = UUID.randomUUID();
//            doNothing().when(bookRepository).delete(id);
//
//            bookAdminService.delete(id);
//
//            verify(bookRepository).delete(id);
//        }
//
//        @Test
//        void shouldThrowNullPointerExceptionWhenIdIsNull() {
//            assertThrows(NullPointerException.class, () -> bookAdminService.delete(null));
//        }
//    }
//}