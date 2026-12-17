//package com.rojas.library.loans.domain;
//
//import com.rojas.library.books.domain.Book;
//import com.rojas.library.books.domain.BookHelper;
//import com.rojas.library.users.domain.User;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Nested;
//import org.junit.jupiter.api.Test;
//
//import java.time.LocalDate;
//import java.util.UUID;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class LoanTest {
//    private LoanHelper  loanHelper;
//
//    @BeforeEach
//    void setUp() {
//        loanHelper = new LoanHelper();
//    }
//
//    @Nested
//    class Constructor {
//        @Test
//        void shouldInstanceALoan() {
//            var date =  LocalDate.now();
//            var bookId =  UUID.randomUUID();
//            var userId = UUID.randomUUID();
//            var loanId = UUID.randomUUID();
//
//            var loan = loanHelper
//                    .setBookId(bookId)
//                    .setUserId(userId)
//                    .setId(loanId)
//                    .setCreationDate(date)
//                    .createNewLoan();
//
//            assertEquals(loanId, loan.getId());
//            assertEquals(bookId, loan.getBookId());
//            assertEquals(userId, loan.getUserId());
//            assertEquals(date, loan.getCreationDate());
//        }
//
//        @Test
//        void shouldThrowExceptionWhenCreationDateIsBeforeThatNow() {
//            var date =  LocalDate.now().plusDays(1);
//            var bookId =  UUID.randomUUID();
//            var userId = UUID.randomUUID();
//            var loanId = UUID.randomUUID();
//
//            var loanBuilder = loanHelper
//                    .setBookId(bookId)
//                    .setUserId(userId)
//                    .setId(loanId)
//                    .setCreationDate(date);
//
//            var ex = assertThrows(
//                    IllegalArgumentException.class,
//                    loanBuilder::createNewLoan
//            );
//
//            assertEquals("creationDate cannot be in the future", ex.getMessage());
//        }
//
//        @Test
//        void shouldThrowNullPointerExceptionWhenAnyArgumentIsNull() {
//
//            var date =  LocalDate.now();
//            var bookId =  UUID.randomUUID();
//            var userId = UUID.randomUUID();
//            var loanId = UUID.randomUUID();
//            var state = LoanState.ACTIVE;
//
//            Book book = new BookHelper()
//                    .setId(bookId)
//                    .createPhysicalBook();
//            User user = new User(userId, "", "", "", false);
//
//            //noinspection DataFlowIssue
//            assertAll(
//                    () -> assertThrows(NullPointerException.class, () -> new Loan(null, date, bookId, userId, state)),
//                    () -> assertThrows(NullPointerException.class, () -> new Loan(loanId, null, book, user, state)),
//                    () -> assertThrows(NullPointerException.class, () -> new Loan(loanId, date, null, user, state)),
//                    () -> assertThrows(NullPointerException.class, () -> new Loan(loanId, date, book, null, state)),
//                    () -> assertThrows(NullPointerException.class, () -> new Loan(loanId, date, book, user, null))
//            );
//        }
//    }
//
//    @Nested
//    class CreateLoan {
//        @Test
//        void shouldCreateANewLoan() {
//            var bookId =  UUID.randomUUID();
//            var userId = UUID.randomUUID();
//
//            Book book = new BookHelper()
//                    .setId(bookId)
//                    .createPhysicalBook();
//            User user = new User(userId, "", "", "", false);
//
//            var loan = Loan.newLoan(bookId, userId, "", "");
//
//            assertNotNull(loan.getId());
//            assertEquals(bookId, loan.getBookId());
//            assertEquals(userId, loan.getUserId());
//            assertEquals(LoanState.ACTIVE, loan.getState());
//        }
//
//        @Test
//        void shouldThrowExceptionWhenAnyArgumentIsNull() {
//            var bookId =  UUID.randomUUID();
//            var userId = UUID.randomUUID();
//
//            //noinspection DataFlowIssue
//            assertAll(
//                    () -> assertThrows(NullPointerException.class, () -> Loan.newLoan(bookId, null)),
//                    () -> assertThrows(NullPointerException.class, () -> Loan.newLoan(null, userId))
//            );
//        }
//    }
//
//    @Nested
//    class ReturnBook {
//        @Test
//        void shouldSetStateReturned() {
//            var loan = loanHelper
//                    .setState(LoanState.ACTIVE)
//                    .createNewLoan();
//
//            loan.returnBook();
//
//            assertEquals(LoanState.RETURNED, loan.getState());
//        }
//
//        @Test
//        void shouldThrowExceptionWhenStateIsReturned() {
//            var loan = loanHelper
//                    .setState(LoanState.RETURNED)
//                    .createNewLoan();
//
//            var ex = assertThrows(IllegalStateException.class, loan::returnBook);
//            assertEquals("Book has been returned", ex.getMessage());
//        }
//    }
//}