package com.rojas.library.loans.infrastructure.persistence.repository;

import com.rojas.library.loans.application.port.out.LoanRepository;
import com.rojas.library.loans.domain.Loan;
import com.rojas.library.loans.infrastructure.persistence.entity.LoanEntity;
import lombok.AllArgsConstructor;
import lombok.NonNull;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@AllArgsConstructor
public class LoanRepositoryImpl implements LoanRepository {
    private final JpaLoanRepository  jpaLoanRepository;

    @Override
    public Optional<Loan> findById(@NonNull UUID loanId) {
        return jpaLoanRepository
                .findById(loanId)
                .map(this::toDomain);
    }

    @Override
    public Optional<UUID> findUserIdByLoanId(@NonNull UUID loanId) {
        return jpaLoanRepository
                .findUserByLoanId(loanId);
    }

    @Override
    public void deleteById(@NonNull UUID loanId) {
        jpaLoanRepository.deleteById(loanId);
    }

    @Override
    public List<Loan> getAll() {
        return jpaLoanRepository
                .findAll()
                .stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public List<Loan> getByUserId(@NonNull UUID userId) {
        return jpaLoanRepository
                .findAllByUserId(userId)
                .stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public void update(@NonNull Loan loan) {
        jpaLoanRepository.save(this.toEntity(loan));
    }

    @Override
    public void save(@NonNull Loan loan) {
        jpaLoanRepository.save(this.toEntity(loan));
    }

    @Override
    public Optional<Loan> getById(@NonNull UUID loanId) {
        return jpaLoanRepository
                .findById(loanId)
                .map(this::toDomain);
    }


    private LoanEntity toEntity(Loan loan) {
        return new LoanEntity(
                loan.getId(),
                loan.getCreationDate(),
                loan.getUserId(),
                loan.getBookId(),
                loan.getUserName(),
                loan.getBookTitle(),
                loan.getState()
        );
    }
    private Loan toDomain(LoanEntity loanEntity) {
        return new Loan(
                loanEntity.getId(),
                loanEntity.getCreationDate(),
                loanEntity.getBookId(),
                loanEntity.getUserId(),
                loanEntity.getBookTitle(),
                loanEntity.getUsername(),
                loanEntity.getState()
        );
    }
}
