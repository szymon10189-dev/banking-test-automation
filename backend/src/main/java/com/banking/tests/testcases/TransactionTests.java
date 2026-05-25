package com.banking.tests.testcases;

import com.banking.tests.dto.TestCaseResult;
import com.banking.tests.runner.AbstractTestCase;

import com.banking.tests.builder.TransactionBuilder;
import com.banking.tests.model.TransactionStatus;
import com.banking.tests.model.TransactionType;
import com.banking.tests.testcases.interfaces.TestCase;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

@Configuration
public class TransactionTests {

    private final ObjectMapper objectMapper;

    public TransactionTests(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Bean
    public TestCase transactionTypeTransfer() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create transfer transaction successfully with from account, to account and fee"; }
            @Override public String getCategory() { return "Multiple Transaction Types"; }
            @Override public String getDescription() { return "Creates a TRANSFER Transaction with fromAccount, toAccount, and fee applied. Expects 201"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var transaction = new TransactionBuilder()
                            .transactionId("TXN-TRANSFER-001").amount(1500.00).currency("EUR")
                            .transactionType(TransactionType.TRANSFER).status(TransactionStatus.COMPLETED)
                            .timestamp(LocalDateTime.of(2024, 5, 20, 14, 30))
                            .fromAccount("ACC-SOURCE-EUR-001").toAccount("ACC-TARGET-EUR-002")
                            .fee(2.50).reference("REF-TRANSFER-2024").description("Monthly rent transfer")
                            .build();
                    var payload = objectMapper.writeValueAsString(transaction);
                    result.setRequestPayload(payload);
                    var response = post("/api/transactions", payload);
                    result.setResponseStatus(response.getStatusCode());
                    result.setResponseBody(response.getBody().asString());
                    assertStatus(response, 201);
                });
            }
        };
    }

    @Bean
    public TestCase transactionTypeDeposit() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create deposit transaction successfully without from account"; }
            @Override public String getCategory() { return "Multiple Transaction Types"; }
            @Override public String getDescription() { return "Creates a DEPOSIT Transaction without fromAccount and expects 201"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var transaction = new TransactionBuilder()
                            .transactionId("TXN-DEPOSIT-001").amount(3000.00).currency("PLN")
                            .transactionType(TransactionType.DEPOSIT).status(TransactionStatus.COMPLETED)
                            .timestamp(LocalDateTime.of(2024, 4, 10, 9, 0))
                            .toAccount("ACC-TARGET-PLN-001").fee(0.0).description("Cash deposit at branch")
                            .build();
                    var payload = objectMapper.writeValueAsString(transaction);
                    result.setRequestPayload(payload);
                    var response = post("/api/transactions", payload);
                    result.setResponseStatus(response.getStatusCode());
                    result.setResponseBody(response.getBody().asString());
                    assertStatus(response, 201);
                });
            }
        };
    }

    @Bean
    public TestCase transactionTypeWithdrawal() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create withdrawal transaction successfully without to account"; }
            @Override public String getCategory() { return "Multiple Transaction Types"; }
            @Override public String getDescription() { return "Creates a WITHDRAWAL Transaction without toAccount and expects 201"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var transaction = new TransactionBuilder()
                            .transactionId("TXN-WITHDRAWAL-001").amount(500.00).currency("GBP")
                            .transactionType(TransactionType.WITHDRAWAL).status(TransactionStatus.COMPLETED)
                            .timestamp(LocalDateTime.of(2024, 3, 5, 11, 15))
                            .fromAccount("ACC-SOURCE-GBP-001").fee(1.00).description("ATM withdrawal")
                            .build();
                    var payload = objectMapper.writeValueAsString(transaction);
                    result.setRequestPayload(payload);
                    var response = post("/api/transactions", payload);
                    result.setResponseStatus(response.getStatusCode());
                    result.setResponseBody(response.getBody().asString());
                    assertStatus(response, 201);
                });
            }
        };
    }

    @Bean
    public TestCase transactionTypePayment() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create payment transaction successfully with reference number"; }
            @Override public String getCategory() { return "Multiple Transaction Types"; }
            @Override public String getDescription() { return "Creates a PAYMENT Transaction with reference number and expects 201"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var transaction = new TransactionBuilder()
                            .transactionId("TXN-PAYMENT-001").amount(249.99).currency("USD")
                            .transactionType(TransactionType.PAYMENT).status(TransactionStatus.COMPLETED)
                            .timestamp(LocalDateTime.of(2024, 6, 15, 16, 45))
                            .fromAccount("ACC-SOURCE-USD-001").toAccount("ACC-MERCHANT-USD-999")
                            .fee(0.50).reference("INV-2024-06-789").description("Online purchase payment")
                            .build();
                    var payload = objectMapper.writeValueAsString(transaction);
                    result.setRequestPayload(payload);
                    var response = post("/api/transactions", payload);
                    result.setResponseStatus(response.getStatusCode());
                    result.setResponseBody(response.getBody().asString());
                    assertStatus(response, 201);
                });
            }
        };
    }

    @Bean
    public TestCase transactionStatusPending() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create transaction successfully when status is PENDING"; }
            @Override public String getCategory() { return "Transaction Statuses"; }
            @Override public String getDescription() { return "Creates a Transaction with PENDING status and expects 201"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var transaction = new TransactionBuilder()
                            .transactionId("TXN-PENDING-001").amount(750.00).currency("EUR")
                            .transactionType(TransactionType.TRANSFER).status(TransactionStatus.PENDING)
                            .timestamp(LocalDateTime.of(2024, 7, 1, 8, 0))
                            .fromAccount("ACC-A-001").toAccount("ACC-B-002").fee(1.50)
                            .build();
                    var payload = objectMapper.writeValueAsString(transaction);
                    result.setRequestPayload(payload);
                    var response = post("/api/transactions", payload);
                    result.setResponseStatus(response.getStatusCode());
                    result.setResponseBody(response.getBody().asString());
                    assertStatus(response, 201);
                });
            }
        };
    }

    @Bean
    public TestCase transactionStatusCompleted() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create transaction successfully when status is COMPLETED"; }
            @Override public String getCategory() { return "Transaction Statuses"; }
            @Override public String getDescription() { return "Creates a Transaction with COMPLETED status and explicit timestamp and expects 201"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var transaction = new TransactionBuilder()
                            .transactionId("TXN-COMPLETED-001").amount(200.00).currency("GBP")
                            .transactionType(TransactionType.DEPOSIT).status(TransactionStatus.COMPLETED)
                            .timestamp(LocalDateTime.of(2024, 8, 10, 15, 22, 45))
                            .toAccount("ACC-GBP-001").fee(0.0).reference("COMPLETED-REF-001")
                            .build();
                    var payload = objectMapper.writeValueAsString(transaction);
                    result.setRequestPayload(payload);
                    var response = post("/api/transactions", payload);
                    result.setResponseStatus(response.getStatusCode());
                    result.setResponseBody(response.getBody().asString());
                    assertStatus(response, 201);
                });
            }
        };
    }

    @Bean
    public TestCase transactionStatusFailed() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create transaction successfully when status is FAILED with fee still applied"; }
            @Override public String getCategory() { return "Transaction Statuses"; }
            @Override public String getDescription() { return "Creates a Transaction with FAILED status where fee is still applied and expects 201"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var transaction = new TransactionBuilder()
                            .transactionId("TXN-FAILED-001").amount(5000.00).currency("USD")
                            .transactionType(TransactionType.TRANSFER).status(TransactionStatus.FAILED)
                            .timestamp(LocalDateTime.of(2024, 9, 3, 10, 5))
                            .fromAccount("ACC-USD-EMPTY-001").toAccount("ACC-USD-TARGET-002")
                            .fee(3.00).description("Failed due to insufficient funds")
                            .build();
                    var payload = objectMapper.writeValueAsString(transaction);
                    result.setRequestPayload(payload);
                    var response = post("/api/transactions", payload);
                    result.setResponseStatus(response.getStatusCode());
                    result.setResponseBody(response.getBody().asString());
                    assertStatus(response, 201);
                });
            }
        };
    }

    @Bean
    public TestCase transactionStatusReversed() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create transaction successfully when status is REVERSED with description"; }
            @Override public String getCategory() { return "Transaction Statuses"; }
            @Override public String getDescription() { return "Creates a Transaction with REVERSED status and description set and expects 201"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var transaction = new TransactionBuilder()
                            .transactionId("TXN-REVERSED-001").amount(320.00).currency("EUR")
                            .transactionType(TransactionType.PAYMENT).status(TransactionStatus.REVERSED)
                            .timestamp(LocalDateTime.of(2024, 10, 12, 13, 0))
                            .fromAccount("ACC-EUR-001").toAccount("ACC-MERCHANT-EUR-010")
                            .fee(0.75).reference("REVERSAL-REF-001")
                            .description("Reversed due to dispute — funds returned to customer")
                            .build();
                    var payload = objectMapper.writeValueAsString(transaction);
                    result.setRequestPayload(payload);
                    var response = post("/api/transactions", payload);
                    result.setResponseStatus(response.getStatusCode());
                    result.setResponseBody(response.getBody().asString());
                    assertStatus(response, 201);
                });
            }
        };
    }
}
