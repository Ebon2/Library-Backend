package com.rojas.library.loans.application.service;

import com.rojas.library.loans.application.port.in.LoanUseCase;
import com.rojas.library.loans.application.port.out.BookRepository;
import com.rojas.library.loans.application.port.out.LoanRepository;
import com.rojas.library.loans.application.service.exceptions.LoanNotFoundException;
import com.rojas.library.loans.application.service.exceptions.UserIsNotTheOwnerException;
import com.rojas.library.loans.application.view.LoanView;
import com.rojas.library.loans.domain.Loan;
import com.rojas.library.loans.domain.events.LoanCreatedEvent;
import com.rojas.library.loans.domain.events.LoanEvents;
import com.rojas.library.loans.domain.LoanState;
import com.rojas.library.loans.domain.events.LoanReturnedEvent;
import com.rojas.library.loans.domain.events.LoanUpdatedEvent;
import com.rojas.library.users.application.port.in.UserAuthUseCase;
import lombok.AllArgsConstructor;
import lombok.NonNull;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@Transactional
@AllArgsConstructor
public class LoanService implements LoanUseCase {
    private final LoanRepository loanRepository;
    private final UserAuthUseCase userAuthUseCase;
    private final ApplicationEventPublisher publisher;
    private final BookRepository bookService;

    @Override
    public LoanView createLoan(@NonNull UUID bookId) {
        var book = bookService.findById(bookId);

        var userId = userAuthUseCase.getCurrentUserId();
        var username = userAuthUseCase.getCurrentUserName();

        var loan = Loan.newLoan(bookId, userId, book.title(), username);

        loanRepository.save(loan);

        publisher.publishEvent(new LoanCreatedEvent(
                loan.getId(),
                userId,
                username,
                Instant.now(),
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
    public LoanView returnLoan(@NonNull UUID loanId) {
        var userId = userAuthUseCase.getCurrentUserId();
        var username = userAuthUseCase.getCurrentUserName();

        var loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new LoanNotFoundException(loanId));

        if (!loan.getUserId().equals(userId))
            throw new UserIsNotTheOwnerException(userId, loanId);

        loan.returnBook();

        publisher.publishEvent(new LoanReturnedEvent(
                loan.getId(),
                userId,
                loan.getBookId(),
                username,
                Instant.now()
        ));

        loanRepository.update(loan);

        return this.toView(loan);
    }

    @Override
    @Transactional(readOnly = true)
    public LoanView getLoanById(@NonNull UUID loanId) {
        var loan =  loanRepository
                .findById(loanId)
                .orElseThrow(() -> new LoanNotFoundException(loanId));

        var userId = userAuthUseCase.getCurrentUserId();

        if (!loan.getUserId().equals(userId))
            throw new UserIsNotTheOwnerException(userId, loanId);

        return this.toView(loan);
    }

    @Override
    public LoanView deleteLoan(@NonNull UUID loanId) {
        var userId = userAuthUseCase.getCurrentUserId();

        var loan = loanRepository
                .findById(loanId)
                .orElseThrow(() -> new LoanNotFoundException(loanId));

        if (!loan.getUserId().equals(userId))
            throw new UserIsNotTheOwnerException(userId, loanId);

        loan.deleteSelf();
        loanRepository.update(loan);

        publisher.publishEvent(new LoanUpdatedEvent(
                loan.getId(),
                userId,
                userAuthUseCase.getCurrentUserName(),
                Instant.now(),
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
