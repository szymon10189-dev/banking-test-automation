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
import net.datafaker.Faker;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

@Configuration
public class EdgeTests {

    private final ObjectMapper objectMapper;
    private final Faker faker = new Faker();

    public EdgeTests(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Bean
    public TestCase edgePersonMinAge() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create person successfully when age is at minimum boundary of 18"; }
            @Override public String getCategory() { return "Edge Cases"; }
            @Override public String getDescription() { return "Creates a Person at minimum age boundary (18) and expects 201"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var person = new PersonBuilder()
                            .firstName(faker.name().firstName())
                            .lastName(faker.name().lastName())
                            .age(18)
                            .dateOfBirth(LocalDateTime.now().minusYears(18).withHour(0).withMinute(0).withSecond(0).withNano(0))
                            .email(faker.internet().emailAddress())
                            .nationalId(faker.idNumber().valid())
                            .address(new AddressBuilder()
                                    .street(faker.address().streetName())
                                    .city(faker.address().city())
                                    .country(faker.address().country())
                                    .zipCode(faker.address().zipCode())
                                    .addressType(AddressType.HOME)
                                    .build())
                            .build();
                    var payload = objectMapper.writeValueAsString(person);
                    result.setRequestPayload(payload);
                    var response = post("/api/persons", payload);
                    result.setResponseStatus(response.getStatusCode());
                    result.setResponseBody(response.getBody().asString());
                    assertStatus(response, 201);
                });
            }
        };
    }

    @Bean
    public TestCase edgePersonMaxFieldLength() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create person successfully when fields have maximum length values"; }
            @Override public String getCategory() { return "Edge Cases"; }
            @Override public String getDescription() { return "Creates a Person with maximum length values in firstName, lastName, email and expects 201"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var person = new PersonBuilder()
                            .firstName("Bartholomew-Alexander")
                            .lastName("Worthington-Chamberlain")
                            .age(40)
                            .dateOfBirth(LocalDateTime.of(1984, 6, 30, 0, 0))
                            .email("bartholomew.worthington.chamberlain@verylongdomain.example.com")
                            .nationalId(faker.idNumber().valid())
                            .address(new AddressBuilder()
                                    .street("Extraordinarily Long Street Name Avenue")
                                    .buildingNumber("999A")
                                    .city(faker.address().city())
                                    .state(faker.address().state())
                                    .country(faker.address().country())
                                    .zipCode(faker.address().zipCode())
                                    .addressType(AddressType.HOME)
                                    .build())
                            .build();
                    var payload = objectMapper.writeValueAsString(person);
                    result.setRequestPayload(payload);
                    var response = post("/api/persons", payload);
                    result.setResponseStatus(response.getStatusCode());
                    result.setResponseBody(response.getBody().asString());
                    assertStatus(response, 201);
                });
            }
        };
    }

    @Bean
    public TestCase edgePersonSpecialCharacters() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create person successfully when name contains special characters"; }
            @Override public String getCategory() { return "Edge Cases"; }
            @Override public String getDescription() { return "Creates a Person with special characters (O'Brien, Müller, García) and expects 201"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var person = new PersonBuilder()
                            .firstName("Séan")
                            .lastName("O'Brien-García")
                            .age(faker.number().numberBetween(25, 60))
                            .dateOfBirth(LocalDateTime.of(faker.number().numberBetween(1965, 1999), faker.number().numberBetween(1, 12), faker.number().numberBetween(1, 28), 0, 0))
                            .email(faker.internet().emailAddress())
                            .nationalId(faker.idNumber().valid())
                            .nationality(faker.nation().nationality())
                            .address(new AddressBuilder()
                                    .street(faker.address().streetName())
                                    .city(faker.address().city())
                                    .country(faker.address().country())
                                    .zipCode(faker.address().zipCode())
                                    .addressType(AddressType.HOME)
                                    .build())
                            .build();
                    var payload = objectMapper.writeValueAsString(person);
                    result.setRequestPayload(payload);
                    var response = post("/api/persons", payload);
                    result.setResponseStatus(response.getStatusCode());
                    result.setResponseBody(response.getBody().asString());
                    assertStatus(response, 201);
                });
            }
        };
    }

    @Bean
    public TestCase edgeAccountZeroBalance() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create account successfully when initial balance is zero"; }
            @Override public String getCategory() { return "Edge Cases"; }
            @Override public String getDescription() { return "Creates a BankAccount with initialBalance = 0 and expects 201"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var owner = new PersonBuilder()
                            .firstName(faker.name().firstName())
                            .lastName(faker.name().lastName())
                            .age(faker.number().numberBetween(25, 60))
                            .dateOfBirth(LocalDateTime.of(faker.number().numberBetween(1965, 1999), faker.number().numberBetween(1, 12), faker.number().numberBetween(1, 28), 0, 0))
                            .email(faker.internet().emailAddress())
                            .nationalId(faker.idNumber().valid())
                            .address(new AddressBuilder()
                                    .street(faker.address().streetName())
                                    .city(faker.address().city())
                                    .country(faker.address().country())
                                    .zipCode(faker.address().zipCode())
                                    .addressType(AddressType.HOME)
                                    .build())
                            .build();
                    var account = new BankAccountBuilder()
                            .accountNumber(faker.finance().iban())
                            .accountType(AccountType.SAVINGS).currency("PLN")
                            .initialBalance(0.0)
                            .openingDate(LocalDateTime.of(2024, 1, 15, 9, 0)).owner(owner)
                            .build();
                    var payload = objectMapper.writeValueAsString(account);
                    result.setRequestPayload(payload);
                    var response = post("/api/accounts", payload);
                    result.setResponseStatus(response.getStatusCode());
                    result.setResponseBody(response.getBody().asString());
                    assertStatus(response, 201);
                });
            }
        };
    }

    @Bean
    public TestCase edgeAccountMaxCreditLimit() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create business account successfully when credit limit is at maximum"; }
            @Override public String getCategory() { return "Edge Cases"; }
            @Override public String getDescription() { return "Creates a BUSINESS BankAccount with maximum creditLimit and expects 201"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var owner = new PersonBuilder()
                            .firstName(faker.name().firstName())
                            .lastName(faker.name().lastName())
                            .age(faker.number().numberBetween(40, 65))
                            .dateOfBirth(LocalDateTime.of(faker.number().numberBetween(1960, 1984), faker.number().numberBetween(1, 12), faker.number().numberBetween(1, 28), 0, 0))
                            .email(faker.internet().emailAddress())
                            .nationalId(faker.idNumber().valid())
                            .address(new AddressBuilder()
                                    .street(faker.address().streetName())
                                    .buildingNumber(faker.address().buildingNumber())
                                    .city(faker.address().city())
                                    .state(faker.address().state())
                                    .country(faker.address().country())
                                    .zipCode(faker.address().zipCode())
                                    .addressType(AddressType.WORK)
                                    .build())
                            .build();
                    var account = new BankAccountBuilder()
                            .accountNumber(faker.finance().iban())
                            .accountType(AccountType.BUSINESS).currency("USD")
                            .initialBalance(1_000_000.00).creditLimit(9_999_999.99).interestRate(2.5)
                            .openingDate(LocalDateTime.of(2020, 3, 1, 8, 0)).owner(owner)
                            .build();
                    var payload = objectMapper.writeValueAsString(account);
                    result.setRequestPayload(payload);
                    var response = post("/api/accounts", payload);
                    result.setResponseStatus(response.getStatusCode());
                    result.setResponseBody(response.getBody().asString());
                    assertStatus(response, 201);
                });
            }
        };
    }

    @Bean
    public TestCase edgeTransactionZeroFee() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create transaction successfully when fee is zero"; }
            @Override public String getCategory() { return "Edge Cases"; }
            @Override public String getDescription() { return "Creates a Transaction with fee explicitly set to 0 and expects 201"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var transaction = new TransactionBuilder()
                            .transactionId(faker.numerify("TXN-######-###"))
                            .amount(500.00).currency("EUR")
                            .transactionType(TransactionType.DEPOSIT).status(TransactionStatus.COMPLETED)
                            .timestamp(LocalDateTime.of(2024, 6, 1, 12, 0))
                            .toAccount(faker.numerify("ACC-######"))
                            .fee(0.0)
                            .description("Fee-free deposit")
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
    public TestCase edgeTransactionLargeAmount() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create transaction successfully when amount is very large"; }
            @Override public String getCategory() { return "Edge Cases"; }
            @Override public String getDescription() { return "Creates a Transaction with a very large amount and expects 201"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var transaction = new TransactionBuilder()
                            .transactionId(faker.numerify("TXN-######-###"))
                            .amount(99_999_999.99).currency("USD")
                            .transactionType(TransactionType.TRANSFER).status(TransactionStatus.PENDING)
                            .timestamp(LocalDateTime.of(2024, 12, 31, 23, 59))
                            .fromAccount(faker.numerify("ACC-######"))
                            .toAccount(faker.numerify("ACC-######"))
                            .fee(250.00)
                            .reference(faker.numerify("REF-######-####"))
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
