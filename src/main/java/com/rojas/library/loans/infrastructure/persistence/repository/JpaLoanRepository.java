package com.rojas.library.loans.infrastructure.persistence.repository;

import com.rojas.library.loans.infrastructure.persistence.entity.LoanEntity;
import org.jspecify.annotations.NullMarked;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@NullMarked
@Repository
public interface JpaLoanRepository extends JpaRepository<LoanEntity, UUID> {
    List<LoanEntity> findAllByUserId(UUID userId);

    @Query("SELECT l.userId FROM LoanEntity l WHERE l.id = :loanId")
    Optional<UUID> findUserByLoanId(@Param("loanId") UUID loanId);
}