package com.example.MoneyTransferApp.service;

import com.example.MoneyTransferApp.dto.TransferRequest;
import com.example.MoneyTransferApp.dto.TransferResponse;
import com.example.MoneyTransferApp.entity.Transaction;
import com.example.MoneyTransferApp.enums.TransactionStatus;
import com.example.MoneyTransferApp.repository.TransactionRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@Transactional
public class TransferService {
    private final TransactionRepository repository;

    public TransferService(TransactionRepository repository) {
        this.repository = repository;
    }

    public TransferResponse transfer(TransferRequest request) {

        Transaction tx = new Transaction();
        tx.setTransactionReference(UUID.randomUUID().toString());
        tx.setFromAccount(request.getFromAccount());
        tx.setToAccount(request.getToAccount());
        tx.setAmount(request.getAmount());

        // Simulated balance check
        if (request.getAmount().compareTo(new BigDecimal("10000")) > 0) {
            tx.setStatus(TransactionStatus.INSUFFICIENT_FUND);
            tx.setStatusMessage("Insufficient balance");
        } else {
            BigDecimal fee = calculateFee(request.getAmount());
            tx.setTransactionFee(fee);
            tx.setBilledAmount(request.getAmount().add(fee));
            tx.setStatus(TransactionStatus.SUCCESSFUL);
            tx.setStatusMessage("Transfer successful");
        }

        repository.save(tx);
        return new TransferResponse(tx.getTransactionReference(), tx.getStatus());
    }

    private BigDecimal calculateFee(BigDecimal amount) {
        BigDecimal fee = amount.multiply(new BigDecimal("0.005"));
        return fee.min(new BigDecimal("100"));
    }
}
