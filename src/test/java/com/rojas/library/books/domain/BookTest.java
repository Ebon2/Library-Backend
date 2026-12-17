package com.rojas.library.books.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BookTest {
    private BookHelper bookHelper;

    @BeforeEach
    void setUp() {
        this.bookHelper = new BookHelper();
    }

    @Nested
    class Constructor {
        @Test
        void shouldThrowExceptionWhenTotalCountIsNegative() {
            bookHelper.setTotalAccount(-1);

            var ex = assertThrows(
                    IllegalArgumentException.class,
                    () -> bookHelper.createPhysicalBook()
            );

            assertEquals("The total count cannot be less than 0", ex.getMessage());
        }

        @Test
        void shouldThrowExceptionWhenActiveLoansIsNegative() {
            bookHelper.setActiveLoans(-1);

            var ex = assertThrows(
                    IllegalArgumentException.class,
                    () -> bookHelper.createPhysicalBook()
            );

            assertEquals("Active loans cannot be negative", ex.getMessage());
        }

        @Test
        void shouldThrowExceptionWhenActiveLoansExceedsTotalCount() {
            bookHelper
                    .setTotalAccount(5)
                    .setActiveLoans(10);

            var ex = assertThrows(
                    IllegalStateException.class,
                    () -> bookHelper.createPhysicalBook()
            );
            assertEquals("Active loans cannot exceed total count", ex.getMessage());
        }
    }

    @Nested
    class ActivateNewLoan {
        @Test
        void shouldIncrementLoanCountAndReduceAvailableItems() {
            Book book = bookHelper
                    .setTotalAccount(10)
                    .setActiveLoans(0)
                    .createPhysicalBook();

            book.activateNewLoan();

            assertEquals(9, book.availableItems());
            assertEquals(1, book.getActiveLoans());
            assertEquals(10, book.getTotalCount());
        }

        @Test
        void shouldThrowErrorWhenAvailableItemsIsZero() {
            Book book = bookHelper
                    .setTotalAccount(10)
                    .setActiveLoans(10)
                    .createPhysicalBook();

            var ex = assertThrows(IllegalStateException.class, book::activateNewLoan);
            assertEquals("No available items for loan", ex.getMessage());
        }
    }

    @Nested
    class ReturnBook {

        @Test
        void shouldReturnABook() {
            Book book = bookHelper
                    .setTotalAccount(10)
                    .setActiveLoans(2)
                    .createPhysicalBook();

            book.returnBook();

            assertEquals(1, book.getActiveLoans());
            assertEquals(9, book.availableItems());
        }

        @Test
        void shouldThrowErrorWhenActiveLoansIsZero() {
            Book book = bookHelper
                    .setTotalAccount(10)
                    .setActiveLoans(0)
                    .createPhysicalBook();

            var ex = assertThrows(IllegalStateException.class, book::returnBook);
            assertEquals("No active loans to return", ex.getMessage());
        }
    }

    @Nested
    class SetTotalCount {
        @Test
        void shouldSetTotalCount() {
            Book book1 = bookHelper
                    .setActiveLoans(0)
                    .setTotalAccount(0)
                    .createPhysicalBook();

            Book book2 = bookHelper
                    .setActiveLoans(0)
                    .setTotalAccount(0)
                    .createPhysicalBook();

            book1.setTotalCount(1);
            book2.setTotalCount(0);

            assertEquals(1, book1.getTotalCount());
            assertEquals(0, book2.getTotalCount());
        }

        @Test
        void shouldThrowErrorWhenTotalCountIsNegative() {
            Book book = bookHelper
                    .setActiveLoans(0)
                    .setTotalAccount(0)
                    .createPhysicalBook();

            var ex = assertThrows(IllegalArgumentException.class, () -> book.setTotalCount(-1));
            assertEquals("The total count cannot be less than 0", ex.getMessage());
        }

        @Test
        void shouldThrowErrorWhenActiveLoansIsGreaterThanTotalCount() {
            Book book = bookHelper
                    .setActiveLoans(5)
                    .setTotalAccount(10)
                    .createPhysicalBook();

            var ex = assertThrows(IllegalStateException.class, () -> book.setTotalCount(4));
            assertEquals("The total count cannot be less than active loans", ex.getMessage());
        }
    }
}