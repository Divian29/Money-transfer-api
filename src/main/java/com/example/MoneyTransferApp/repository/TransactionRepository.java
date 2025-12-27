package com.example.MoneyTransferApp.repository;

import com.example.MoneyTransferApp.entity.Transaction;
import com.example.MoneyTransferApp.enums.TransactionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction, Long>, JpaSpecificationExecutor<Transaction> {
    Optional<Transaction> findByTransactionReference(String reference);

    List<Transaction> findByStatusAndCommissionWorthyFalse(TransactionStatus status);

    @Query("SELECT t FROM Transaction t WHERE t.createdAt >= :start AND t.createdAt <= :end")
    List<Transaction> findByCreatedAtBetween(
            LocalDateTime start,
            LocalDateTime end
    );



}
