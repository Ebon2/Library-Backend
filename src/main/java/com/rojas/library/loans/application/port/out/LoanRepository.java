package com.rojas.library.loans.application.port.out;

import com.rojas.library.loans.application.view.LoanAdminView;
import com.rojas.library.loans.domain.Loan;
import lombok.NonNull;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LoanRepository {
    Optional<Loan> findById(@NonNull UUID loanId);

    Optional<UUID> findUserIdByLoanId(@NonNull UUID loanId);

    void deleteById(@NonNull UUID loanId);

    List<Loan> getAll();

    List<Loan> getByUserId(@NonNull UUID userId);

    void update(@NonNull Loan loan);

    void save(@NonNull Loan loan);

    Optional<Loan> getById(@NonNull UUID loanId);
}
