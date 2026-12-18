package com.rojas.library.loans.application.service;

import com.rojas.library.loans.application.port.in.LoanUseCase;
import com.rojas.library.loans.application.port.out.BookRepository;
import com.rojas.library.loans.application.port.out.LoanRepository;
import com.rojas.library.loans.application.service.exceptions.LoanNotFoundException;
import com.rojas.library.loans.application.service.exceptions.UserIsNotTheOwnerException;
import com.rojas.library.loans.application.view.LoanView;
import com.rojas.library.loans.domain.Loan;
import com.rojas.library.loans.domain.LoanState;
import com.rojas.library.loans.domain.events.LoanEvents;
import com.rojas.library.users.application.port.in.UserAuthUseCase;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@Transactional
public class LoanService implements LoanUseCase {
    public LoanService(
            final LoanRepository loanRepository,
            final UserAuthUseCase userAuthUseCase,
            final ApplicationEventPublisher publisher,
            final BookRepository bookService
    ) {
        this.loanRepository  = loanRepository;
        this.userAuthUseCase = userAuthUseCase;
        this.publisher       = publisher;
        this.bookService     = bookService;
    }

    private final LoanRepository loanRepository;
    private final UserAuthUseCase userAuthUseCase;
    private final ApplicationEventPublisher publisher;
    private final BookRepository bookService;

    @Override
    public LoanView createLoan(UUID bookId) {
        var book = bookService.findById(bookId);

        var userId = userAuthUseCase.getCurrentUserId();
        var username = userAuthUseCase.getCurrentUserName();

        var loan = Loan.newLoan(bookId, userId, book.title(), username);

        loanRepository.save(loan);

        publisher.publishEvent(LoanEvents.createEvent(
                loan.getId(),
                userId,
                username,
                bookId
        ));

        return this.toView(loan);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LoanView> getLoansByUserId() {
        var userId = userAuthUseCase.getCurrentUserId();
        return loanRepository
                .getByUserId(userId)
                .stream()
                .filter(loan -> loan.getState() != LoanState.DELETED)
                .map(this::toView)
                .toList();
    }

    @Override
    public LoanView returnLoan(UUID loanId) {
        var userId = userAuthUseCase.getCurrentUserId();
        var username = userAuthUseCase.getCurrentUserName();

        var loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new LoanNotFoundException(loanId));

        if (!loan.getUserId().equals(userId))
            throw new UserIsNotTheOwnerException(userId, loanId);

        loan.returnBook();

        publisher.publishEvent(LoanEvents.returnedEvent(
                loan.getId(),
                userId,
                loan.getBookId(),
                username
        ));

        loanRepository.update(loan);

        return this.toView(loan);
    }

    @Override
    @Transactional(readOnly = true)
    public LoanView getLoanById(UUID loanId) {
        var loan =  loanRepository
                .findById(loanId)
                .orElseThrow(() -> new LoanNotFoundException(loanId));

        var userId = userAuthUseCase.getCurrentUserId();

        if (!loan.getUserId().equals(userId))
            throw new UserIsNotTheOwnerException(userId, loanId);

        return this.toView(loan);
    }

    @Override
    public LoanView deleteLoan(UUID loanId) {
        var userId = userAuthUseCase.getCurrentUserId();

        var loan = loanRepository
                .findById(loanId)
                .orElseThrow(() -> new LoanNotFoundException(loanId));

        if (!loan.getUserId().equals(userId))
            throw new UserIsNotTheOwnerException(userId, loanId);

        loan.deleteSelf();
        loanRepository.update(loan);

        publisher.publishEvent(LoanEvents.updateEvent(
                loan.getId(),
                userId,
                userAuthUseCase.getCurrentUserName(),
                Map.of("state", LoanState.DELETED)
        ));

        return toView(loan);
    }

    private LoanView toView(Loan loan) {
        return new LoanView(
                loan.getId(),
                loan.getUserName(),
                loan.getBookTitle(),
                loan.getState(),
                loan.getCreationDate()
        );
    }
}
