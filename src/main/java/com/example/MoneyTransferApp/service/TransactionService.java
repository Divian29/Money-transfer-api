package com.example.MoneyTransferApp.service;

import com.example.MoneyTransferApp.entity.Transaction;
import com.example.MoneyTransferApp.enums.TransactionStatus;
import com.example.MoneyTransferApp.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TransactionService {
    private final TransactionRepository repository;

    public List<Transaction> search(
            TransactionStatus status,
            String accountNumber,
            LocalDate startDate,
            LocalDate endDate
    ) {

        List<Transaction> transactions = repository.findAll();

        return transactions.stream()
                .filter(tx -> status == null || tx.getStatus() == status)
                .filter(tx -> accountNumber == null
                        || accountNumber.equals(tx.getFromAccount())
                        || accountNumber.equals(tx.getToAccount()))
                .filter(tx -> startDate == null
                        || !tx.getCreatedAt().toLocalDate().isBefore(startDate))
                .filter(tx -> endDate == null
                        || !tx.getCreatedAt().toLocalDate().isAfter(endDate))
                .toList();
}
}