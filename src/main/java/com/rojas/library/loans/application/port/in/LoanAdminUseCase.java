package com.rojas.library.loans.application.port.in;

import com.rojas.library.loans.application.view.LoanAdminView;
import com.rojas.library.loans.application.view.LoanView;

import java.util.List;
import java.util.UUID;

public interface LoanAdminUseCase {
    List<LoanView> getAllLoans();

    void deleteLoan(
            UUID loanId
    );

    List<LoanView> getAllLoansByUserName(
            String userName
    );

    LoanAdminView findById(
            UUID loanId
    );
}
