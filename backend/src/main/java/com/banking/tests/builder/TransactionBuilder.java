package com.banking.tests.builder;

import com.banking.tests.model.Transaction;
import com.banking.tests.model.TransactionStatus;
import com.banking.tests.model.TransactionType;

import java.time.LocalDateTime;

public class TransactionBuilder {

    private final Transaction transaction = new Transaction();

    public TransactionBuilder transactionId(String transactionId) {
        transaction.setTransactionId(transactionId);
        return this;
    }

    public TransactionBuilder amount(double amount) {
        transaction.setAmount(amount);
        return this;
    }

    public TransactionBuilder currency(String currency) {
        transaction.setCurrency(currency);
        return this;
    }

    public TransactionBuilder transactionType(TransactionType transactionType) {
        transaction.setTransactionType(transactionType);
        return this;
    }

    public TransactionBuilder status(TransactionStatus status) {
        transaction.setStatus(status);
        return this;
    }

    public TransactionBuilder timestamp(LocalDateTime timestamp) {
        transaction.setTimestamp(timestamp);
        return this;
    }

    public TransactionBuilder toAccount(String toAccount) {
        transaction.setToAccount(toAccount);
        return this;
    }

    public TransactionBuilder fromAccount(String fromAccount) {
        transaction.setFromAccount(fromAccount);
        return this;
    }

    public TransactionBuilder fee(double fee) {
        transaction.setFee(fee);
        return this;
    }

    public TransactionBuilder reference(String reference) {
        transaction.setReference(reference);
        return this;
    }

    public TransactionBuilder description(String description) {
        transaction.setDescription(description);
        return this;
    }

    public Transaction build() {
        return transaction;
    }
}
