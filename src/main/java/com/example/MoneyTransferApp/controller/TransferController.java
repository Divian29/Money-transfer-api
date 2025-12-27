package com.example.MoneyTransferApp.controller;

import com.example.MoneyTransferApp.dto.TransferRequest;
import com.example.MoneyTransferApp.dto.TransferResponse;
import com.example.MoneyTransferApp.entity.Transaction;
import com.example.MoneyTransferApp.entity.TransactionSummary;
import com.example.MoneyTransferApp.enums.TransactionStatus;
import com.example.MoneyTransferApp.service.SummaryService;
import com.example.MoneyTransferApp.service.TransactionService;
import com.example.MoneyTransferApp.service.TransferService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/transfers")
@RequiredArgsConstructor
public class TransferController {
    private final TransferService transfers;

    @PostMapping
    public ResponseEntity<TransferResponse> transfer(
            @RequestBody @Valid TransferRequest request) {

        TransferResponse response = transfers.transfer(request);
        return ResponseEntity.ok(response);
    }


}
