package com.rojas.library.loans.application.port.in;

import com.rojas.library.loans.application.view.LoanView;
import lombok.NonNull;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

public interface LoanUseCase {

    @Transactional
    LoanView createLoan(@NonNull UUID bookId);

    List<LoanView> getLoansByUserId();

    @Transactional
    LoanView returnLoan(@NonNull UUID loanId);

    LoanView getLoanById(@NonNull UUID loanId);

    LoanView deleteLoan(@NonNull UUID loanId);
}
