package com.example.MoneyTransferApp.controller;

import com.example.MoneyTransferApp.entity.Transaction;
import com.example.MoneyTransferApp.entity.TransactionSummary;
import com.example.MoneyTransferApp.enums.TransactionStatus;
import com.example.MoneyTransferApp.service.SummaryService;
import com.example.MoneyTransferApp.service.TransactionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
@Slf4j
public class TransactionController {
    private final TransactionService service;
    private final SummaryService summaryService;

    @GetMapping
    public ResponseEntity<List<Transaction>> search(
            @RequestParam(required = false) TransactionStatus status,
            @RequestParam(required = false) String accountNumber,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate endDate
    ) {
        return ResponseEntity.ok(
                service.search(status, accountNumber, startDate, endDate)
        );
    }

    @GetMapping("/summary")
    public ResponseEntity<TransactionSummary> summary(
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date
    ) {
        log.info("Summary endpoint called with date param: {}", date);
        LocalDate targetDate = (date == null) ? LocalDate.now() : date;
        log.info("Using target date: {}", targetDate);
        return ResponseEntity.ok(summaryService.get(targetDate));
    }

}
