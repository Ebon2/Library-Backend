package com.rojas.library.loans.application.port.in;

import com.rojas.library.loans.application.view.LoanView;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

public interface LoanUseCase {

    @Transactional
    LoanView createLoan(UUID bookId);

    List<LoanView> getLoansByUserId();

    @Transactional
    LoanView returnLoan(UUID loanId);

    LoanView getLoanById(UUID loanId);

    LoanView deleteLoan(UUID loanId);
}
