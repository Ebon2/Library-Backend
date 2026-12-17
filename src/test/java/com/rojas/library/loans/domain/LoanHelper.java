//package com.rojas.library.loans.domain;
//
//import com.rojas.library.books.domain.Book;
//import com.rojas.library.books.domain.BookHelper;
//import com.rojas.library.users.domain.User;
//
//import java.time.LocalDate;
//import java.util.UUID;
//
//public class LoanHelper {
//
//    private UUID id;
//    private UUID bookId;
//    private UUID userId;
//
//    private LocalDate creationDate;
//    private LoanState state;
//
//    public LoanHelper() {
//        this.id = UUID.randomUUID();
//        this.userId = UUID.randomUUID();
//        this.bookId = UUID.randomUUID();
//        this.creationDate = LocalDate.now();
//        this.state = LoanState.ACTIVE;
//    }
//
//    public LoanHelper setId(UUID id) {
//        this.id = id;
//        return this;
//    }
//
//    public LoanHelper setCreationDate(LocalDate creationDate) {
//        this.creationDate = creationDate;
//        return this;
//    }
//
//    public LoanHelper setState(LoanState state) {
//        this.state = state;
//        return this;
//    }
//
//
//    public LoanHelper setUserId(UUID userId) {
//        this.userId = userId;
//        return this;
//    }
//
//    public LoanHelper setBookId(UUID bookId) {
//        this.bookId = bookId;
//        return this;
//    }
//
//    public Loan createNewLoan() {
//        return new Loan(id,
//                creationDate,
//                new BookHelper().setId(bookId).createPhysicalBook(),
//                new User(userId, "", "", "", false),
//                state
//        );
//    }
//}
