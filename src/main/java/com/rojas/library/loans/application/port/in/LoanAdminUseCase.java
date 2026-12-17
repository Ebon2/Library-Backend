package com.rojas.library.loans.application.port.in;

import com.rojas.library.loans.application.view.LoanAdminView;
import com.rojas.library.loans.application.view.LoanView;
import lombok.NonNull;

import java.util.List;
import java.util.UUID;

public interface LoanAdminUseCase {
    List<LoanView> getAllLoans();

    void deleteLoan(
            @NonNull UUID loanId
    );

    List<LoanView> getAllLoansByUserName(
            @NonNull String userName
    );

    LoanAdminView findById(
            @NonNull UUID loanId
    );
}
