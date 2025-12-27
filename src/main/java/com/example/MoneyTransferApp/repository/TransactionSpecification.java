package com.example.MoneyTransferApp.repository;

import com.example.MoneyTransferApp.entity.Transaction;
import com.example.MoneyTransferApp.enums.TransactionStatus;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public final class TransactionSpecification {
    private TransactionSpecification() {}

    public static Specification<Transaction> filter(
            TransactionStatus status,
            String accountNumber,
            LocalDate startDate,
            LocalDate endDate
    ) {
        return (Root<Transaction> root,
                CriteriaQuery<?> query,
                CriteriaBuilder cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            if (status != null) {
                predicates.add(cb.equal(root.get("status"), status));
            }

            if (accountNumber != null && !accountNumber.isBlank()) {
                predicates.add(
                        cb.or(
                                cb.equal(root.get("fromAccount"), accountNumber),
                                cb.equal(root.get("toAccount"), accountNumber)
                        )
                );
            }

            if (startDate != null) {
                predicates.add(
                        cb.greaterThanOrEqualTo(
                                root.get("createdAt"),
                                startDate.atStartOfDay()
                        )
                );
            }

            if (endDate != null) {
                predicates.add(
                        cb.lessThanOrEqualTo(
                                root.get("createdAt"),
                                endDate.atTime(23, 59, 59)
                        )
                );
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
