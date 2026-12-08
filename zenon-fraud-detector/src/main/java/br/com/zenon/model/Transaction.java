package br.com.zenon.model;

import java.math.BigDecimal;

public record Transaction(
        int step,
        Transaction_Type type,
        BigDecimal amount,
        TransactionCustomer origin,
        TransactionCustomer recipient,
        boolean isFraud,
        boolean isFlaggedFraud
) {
}
