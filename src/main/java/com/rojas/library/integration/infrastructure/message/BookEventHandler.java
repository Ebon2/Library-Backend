package com.rojas.library.integration.infrastructure.message;

import com.rojas.library.books.application.port.in.BookAdminUseCase;
import com.rojas.library.loans.domain.events.LoanCreatedEvent;
import com.rojas.library.loans.domain.events.LoanReturnedEvent;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class BookEventHandler {
    private final BookAdminUseCase service;

    public BookEventHandler(final BookAdminUseCase service) {
        this.service = service;
    }

    @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT)
    public void on(LoanCreatedEvent e) {
        service.activateNewLoan(e.bookId());
    }

    @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT)
    public void on(LoanReturnedEvent e) {
        service.returnLoan(e.bookId());
    }
}
