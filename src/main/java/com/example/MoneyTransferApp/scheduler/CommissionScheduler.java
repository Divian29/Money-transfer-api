package com.example.MoneyTransferApp.scheduler;

import com.example.MoneyTransferApp.service.CommissionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class CommissionScheduler {
    private final CommissionService commissionService;

    @Scheduled(cron = "*/30 * * * * *") // 1:00 AM daily
    public void runCommissionProcessing() {
        commissionService.processCommission();
    }
}
