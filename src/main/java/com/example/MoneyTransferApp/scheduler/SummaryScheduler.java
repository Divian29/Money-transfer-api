package com.example.MoneyTransferApp.scheduler;

import com.example.MoneyTransferApp.service.SummaryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Slf4j
@Component
@RequiredArgsConstructor
public class SummaryScheduler {
    private final SummaryService summaryService;

    @Scheduled(cron = "0 59 23 * * *") // 11:59 PM daily
    public void runDailySummary() {
        summaryService.generate(LocalDate.now());
    }
}
