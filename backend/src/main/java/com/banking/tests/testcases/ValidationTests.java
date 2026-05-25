package com.banking.tests.testcases;

import com.banking.tests.dto.TestCaseResult;
import com.banking.tests.runner.AbstractTestCase;

import com.banking.tests.builder.AddressBuilder;
import com.banking.tests.builder.BankAccountBuilder;
import com.banking.tests.builder.PersonBuilder;
import com.banking.tests.builder.TransactionBuilder;
import com.banking.tests.model.AccountType;
import com.banking.tests.model.AddressType;
import com.banking.tests.model.TransactionStatus;
import com.banking.tests.model.TransactionType;
import com.banking.tests.testcases.interfaces.TestCase;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

@Configuration
public class ValidationTests {

    private final ObjectMapper objectMapper;

    public ValidationTests(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Bean
    public TestCase negativePersonMissingFirstname() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should return 400 when person firstName is missing"; }
            @Override public String getCategory() { return "Validation"; }
            @Override public String getDescription() { return "Sends a Person payload without firstName and expects 400 Bad Request"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var person = new PersonBuilder()
                            .lastName("NoFirstName").age(30)
                            .dateOfBirth(LocalDateTime.of(1994, 1, 1, 0, 0))
                            .email("no.firstname@example.com").nationalId("XX000000001")
                            .address(new AddressBuilder().street("Missing Street").city("Nowhere")
                                    .country("Unknown").zipCode("00-000").addressType(AddressType.HOME)
                                    .build())
                            .build();
                    var payload = objectMapper.writeValueAsString(person);
                    result.setRequestPayload(payload);
                    var response = post("/api/persons", payload);
                    result.setResponseStatus(response.getStatusCode());
                    result.setResponseBody(response.getBody().asString());
                    assertStatus(response, 400);
                });
            }
        };
    }

    @Bean
    public TestCase negativePersonInvalidEmail() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should return 400 when person email format is invalid"; }
            @Override public String getCategory() { return "Validation"; }
            @Override public String getDescription() { return "Sends a Person payload with an invalid email format and expects 400 Bad Request"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var person = new PersonBuilder()
                            .firstName("Bad").lastName("Email").age(25)
                            .dateOfBirth(LocalDateTime.of(1999, 3, 3, 0, 0))
                            .email("not-a-valid-email").nationalId("XX000000002")
                            .address(new AddressBuilder().street("Invalid Lane").city("Errorville")
                                    .country("Unknown").zipCode("00-001").addressType(AddressType.HOME)
                                    .build())
                            .build();
                    var payload = objectMapper.writeValueAsString(person);
                    result.setRequestPayload(payload);
                    var response = post("/api/persons", payload);
                    result.setResponseStatus(response.getStatusCode());
                    result.setResponseBody(response.getBody().asString());
                    assertStatus(response, 400);
                });
            }
        };
    }

    @Bean
    public TestCase negativeAccountNegativeBalance() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should return 400 when account initial balance is negative"; }
            @Override public String getCategory() { return "Validation"; }
            @Override public String getDescription() { return "Sends a BankAccount payload with negative initialBalance and expects 400 Bad Request"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var owner = new PersonBuilder()
                            .firstName("Negative").lastName("Balance").age(30)
                            .dateOfBirth(LocalDateTime.of(1994, 6, 6, 0, 0))
                            .email("negative.balance@example.com").nationalId("XX000000003")
                            .address(new AddressBuilder().street("Debt Street").city("Overdraft City")
                                    .country("Unknown").zipCode("00-002").addressType(AddressType.HOME)
                                    .build())
                            .build();
                    var account = new BankAccountBuilder()
                            .accountNumber("XX-NEG-BALANCE-001").accountType(AccountType.CHECKING)
                            .currency("USD").initialBalance(-500.00)
                            .openingDate(LocalDateTime.of(2024, 1, 1, 9, 0)).owner(owner)
                            .build();
                    var payload = objectMapper.writeValueAsString(account);
                    result.setRequestPayload(payload);
                    var response = post("/api/accounts", payload);
                    result.setResponseStatus(response.getStatusCode());
                    result.setResponseBody(response.getBody().asString());
                    assertStatus(response, 400);
                });
            }
        };
    }

    @Bean
    public TestCase negativeTransactionMissingToAccount() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should return 400 when transfer transaction is missing toAccount"; }
            @Override public String getCategory() { return "Validation"; }
            @Override public String getDescription() { return "Sends a TRANSFER Transaction without toAccount and expects 400 Bad Request"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var transaction = new TransactionBuilder()
                            .transactionId("TXN-MISSING-TO-001").amount(100.00).currency("EUR")
                            .transactionType(TransactionType.TRANSFER).status(TransactionStatus.PENDING)
                            .timestamp(LocalDateTime.of(2024, 1, 1, 0, 0))
                            .fromAccount("ACC-SOURCE-001")
                            .build();
                    var payload = objectMapper.writeValueAsString(transaction);
                    result.setRequestPayload(payload);
                    var response = post("/api/transactions", payload);
                    result.setResponseStatus(response.getStatusCode());
                    result.setResponseBody(response.getBody().asString());
                    assertStatus(response, 400);
                });
            }
        };
    }
}
