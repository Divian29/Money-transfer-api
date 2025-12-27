package com.example.MoneyTransferApp.service;

import com.example.MoneyTransferApp.entity.Transaction;
import com.example.MoneyTransferApp.entity.TransactionSummary;
import com.example.MoneyTransferApp.repository.TransactionRepository;
import com.example.MoneyTransferApp.repository.TransactionSummaryRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Objects;
import static com.example.MoneyTransferApp.enums.TransactionStatus.SUCCESSFUL;

@Service
@RequiredArgsConstructor
@Transactional
public class SummaryService {
    private final TransactionRepository txRepo;
    private final TransactionSummaryRepository summaryRepo;

    public TransactionSummary generate(LocalDate date) {

        // Prevent duplicates
        summaryRepo.findBySummaryDate(date)
                .ifPresent(summaryRepo::delete);

        List<Transaction> txs = txRepo.findByCreatedAtBetween(
                date.atStartOfDay(),
                date.atTime(LocalTime.MAX)
        );

        long successful = txs.stream()
                .filter(t -> t.getStatus() == SUCCESSFUL)
                .count();

        BigDecimal totalAmount = txs.stream()
                .filter(t -> t.getStatus() == SUCCESSFUL)
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalCommission = txs.stream()
                .map(Transaction::getCommission)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        TransactionSummary summary = new TransactionSummary();
        summary.setSummaryDate(date);
        summary.setTotalTransactions(txs.size());
        summary.setSuccessful(successful);
        summary.setFailed(txs.size() - successful);
        summary.setTotalAmount(totalAmount);
        summary.setTotalCommission(totalCommission);

        return summaryRepo.save(summary);
    }

    public TransactionSummary get(LocalDate date) {
        return summaryRepo.findBySummaryDate(date)
                .orElseGet(() -> generate(date));
    }
}
