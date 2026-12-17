package com.rojas.library.loans.application.service;

import com.rojas.library.loans.application.port.in.LoanAdminUseCase;
import com.rojas.library.loans.application.port.out.LoanRepository;
import com.rojas.library.loans.application.service.exceptions.ConflictOfInterestException;
import com.rojas.library.loans.application.service.exceptions.LoanNotFoundException;
import com.rojas.library.loans.application.view.LoanAdminView;
import com.rojas.library.loans.application.view.LoanView;
import com.rojas.library.loans.domain.Loan;
import com.rojas.library.loans.domain.events.LoanDeletedEvent;
import com.rojas.library.loans.domain.events.LoanEvents;
import com.rojas.library.users.application.port.in.UserAuthUseCase;
import lombok.AllArgsConstructor;
import lombok.NonNull;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
@AllArgsConstructor
public class LoanAdminService implements LoanAdminUseCase {
    private final LoanRepository loanRepository;
    private final UserAuthUseCase userAuth;
    private final ApplicationEventPublisher publisher;

    @Override
    @Transactional(readOnly = true)
    public List<LoanView> getAllLoans() {
        userAuth.requireCurrentAdmin();

        return loanRepository
                .getAll()
                .stream()
                .map(this::toView)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<LoanView> getAllLoansByUserName(
            @NonNull String userName
    ) {
        userAuth.requireCurrentAdmin();

        var user = userAuth.getIdByUserName(userName);

        return loanRepository
                .getByUserId(user)
                .stream()
                .map(this::toView)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public LoanAdminView findById(@NonNull UUID loanId) {
        userAuth.requireCurrentAdmin();

        return loanRepository
                .getById(loanId)
                .map(this::toAdminView)
                .orElseThrow(() -> new LoanNotFoundException(loanId));
    }

    @Override
    public void deleteLoan(@NonNull UUID loanId) {
        userAuth.requireCurrentAdmin();

        var adminId = userAuth.getCurrentUserId();

        var loanUserId = loanRepository
                .findUserIdByLoanId(loanId)
                .orElseThrow(() -> new LoanNotFoundException(loanId));

        if (loanUserId.equals(adminId))
            throw new ConflictOfInterestException(loanUserId);

        loanRepository.deleteById(loanId);

        publisher.publishEvent(new LoanDeletedEvent(
                loanId, adminId, userAuth.getCurrentUserName(), Instant.now()
        ));
    }

    private LoanAdminView toAdminView(Loan loan) {
        return new LoanAdminView(
                loan.getId(),
                loan.getUserId(),
                loan.getBookId(),
                loan.getUserName(),
                loan.getBookTitle(),
                loan.getCreationDate(),
                loan.getState()
        );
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
