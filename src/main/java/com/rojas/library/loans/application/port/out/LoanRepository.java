package com.rojas.library.loans.application.port.out;

import com.rojas.library.loans.application.view.LoanAdminView;
import com.rojas.library.loans.domain.Loan;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LoanRepository {
    Optional<Loan> findById(UUID loanId);

    Optional<UUID> findUserIdByLoanId(UUID loanId);

    void deleteById(UUID loanId);

    List<Loan> getAll();

    List<Loan> getByUserId(UUID userId);

    void update(Loan loan);

    void save(Loan loan);

    Optional<Loan> getById(UUID loanId);
}
