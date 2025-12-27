package com.example.MoneyTransferApp;

import com.example.MoneyTransferApp.dto.TransferRequest;
import com.example.MoneyTransferApp.dto.TransferResponse;
import com.example.MoneyTransferApp.entity.Transaction;
import com.example.MoneyTransferApp.enums.TransactionStatus;
import com.example.MoneyTransferApp.repository.TransactionRepository;
import com.example.MoneyTransferApp.service.TransferService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class TransferServiceTest {
    @Mock
    private TransactionRepository repository;

    @InjectMocks
    private TransferService transferService;

    @Test
    void shouldProcessSuccessfulTransfer() {
        TransferRequest request = new TransferRequest();
        request.setFromAccount("A1");
        request.setToAccount("B1");
        request.setAmount(new BigDecimal("1000"));

        TransferResponse response = transferService.transfer(request);

        assertNotNull(response.getTransactionReference());
        assertEquals(TransactionStatus.SUCCESSFUL, response.getStatus());
        verify(repository).save(any(Transaction.class));
    }

    @Test
    void shouldFailWhenInsufficientFunds() {
        TransferRequest request = new TransferRequest();
        request.setFromAccount("A1");
        request.setToAccount("B1");
        request.setAmount(new BigDecimal("20000"));
        TransferResponse response = transferService.transfer(request);

        assertEquals(TransactionStatus.INSUFFICIENT_FUND, response.getStatus());
    }
}