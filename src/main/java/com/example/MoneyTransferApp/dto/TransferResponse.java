package com.example.MoneyTransferApp.dto;

import com.example.MoneyTransferApp.enums.TransactionStatus;
import lombok.*;

@Getter
@NoArgsConstructor
@Setter
@AllArgsConstructor
public class TransferResponse {
    private String transactionReference;

    private TransactionStatus status;
}
