package com.example.MoneyTransferApp.service;

import com.example.MoneyTransferApp.entity.Transaction;
import com.example.MoneyTransferApp.enums.TransactionStatus;
import com.example.MoneyTransferApp.repository.TransactionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

import static com.example.MoneyTransferApp.enums.TransactionStatus.SUCCESSFUL;

@Service
@RequiredArgsConstructor
@Transactional
public class CommissionService {
    private final TransactionRepository repository;

    public void processCommission() {
        List<Transaction> txs = repository.findAll().stream()
                .filter(t -> t.getStatus() == SUCCESSFUL)
                .filter(t -> !t.isCommissionWorthy())
                .toList();

        txs.forEach(tx -> {
            BigDecimal commission =
                    tx.getTransactionFee().multiply(new BigDecimal("0.2"));
            tx.setCommission(commission);
            tx.setCommissionWorthy(true);
        });

        repository.saveAll(txs);
    }
}
