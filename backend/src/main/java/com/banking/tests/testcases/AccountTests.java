package com.banking.tests.testcases;

import com.banking.tests.dto.TestCaseResult;
import com.banking.tests.runner.AbstractTestCase;

import com.banking.tests.builder.AddressBuilder;
import com.banking.tests.builder.BankAccountBuilder;
import com.banking.tests.builder.PersonBuilder;
import com.banking.tests.model.AccountType;
import com.banking.tests.model.AddressType;
import com.banking.tests.testcases.interfaces.TestCase;
import com.fasterxml.jackson.databind.ObjectMapper;
import net.datafaker.Faker;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

@Configuration
public class AccountTests {

    private final ObjectMapper objectMapper;
    private final Faker faker = new Faker();

    public AccountTests(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Bean
    public TestCase accountTypeSavings() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create savings account successfully with low interest rate"; }
            @Override public String getCategory() { return "Multiple Account Types"; }
            @Override public String getDescription() { return "Creates a SAVINGS BankAccount with low interest rate and expects 201"; }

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
                            .initialBalance(5000.00).interestRate(1.5)
                            .openingDate(LocalDateTime.of(2023, 3, 20, 10, 0)).owner(owner)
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
    public TestCase accountTypeChecking() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create checking account successfully with zero interest rate"; }
            @Override public String getCategory() { return "Multiple Account Types"; }
            @Override public String getDescription() { return "Creates a CHECKING BankAccount with zero interest rate and expects 201"; }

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
                            .accountType(AccountType.CHECKING).currency("GBP")
                            .initialBalance(1200.00).interestRate(0.0)
                            .openingDate(LocalDateTime.of(2022, 9, 1, 9, 30)).owner(owner)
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
    public TestCase accountTypeBusiness() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create business account successfully with high credit limit"; }
            @Override public String getCategory() { return "Multiple Account Types"; }
            @Override public String getDescription() { return "Creates a BUSINESS BankAccount with high credit limit and expects 201"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var owner = new PersonBuilder()
                            .firstName(faker.name().firstName())
                            .lastName(faker.name().lastName())
                            .age(faker.number().numberBetween(35, 65))
                            .dateOfBirth(LocalDateTime.of(faker.number().numberBetween(1960, 1989), faker.number().numberBetween(1, 12), faker.number().numberBetween(1, 28), 0, 0))
                            .email(faker.internet().emailAddress())
                            .nationalId(faker.idNumber().valid())
                            .address(new AddressBuilder()
                                    .street(faker.address().streetName())
                                    .buildingNumber(faker.address().buildingNumber())
                                    .city(faker.address().city())
                                    .country(faker.address().country())
                                    .zipCode(faker.address().zipCode())
                                    .addressType(AddressType.WORK)
                                    .build())
                            .build();
                    var iban = faker.finance().iban();
                    var account = new BankAccountBuilder()
                            .accountNumber(iban)
                            .accountType(AccountType.BUSINESS).currency("CZK")
                            .initialBalance(500_000.00).creditLimit(2_000_000.00).interestRate(3.75)
                            .iban(iban).swiftCode(faker.finance().bic()).branch(faker.address().city() + " Central")
                            .openingDate(LocalDateTime.of(2019, 5, 10, 8, 0)).owner(owner)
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
    public TestCase accountCurrencyUsd() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create account successfully when currency is USD"; }
            @Override public String getCategory() { return "Multiple Account Types"; }
            @Override public String getDescription() { return "Creates a BankAccount with USD currency and expects 201"; }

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
                            .accountType(AccountType.CHECKING).currency("USD")
                            .initialBalance(3500.00)
                            .openingDate(LocalDateTime.of(2024, 2, 1, 10, 0)).owner(owner)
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
    public TestCase accountCurrencyEur() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create account successfully when currency is EUR"; }
            @Override public String getCategory() { return "Multiple Account Types"; }
            @Override public String getDescription() { return "Creates a BankAccount with EUR currency and expects 201"; }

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
                    var iban = faker.finance().iban();
                    var account = new BankAccountBuilder()
                            .accountNumber(iban)
                            .accountType(AccountType.SAVINGS).currency("EUR")
                            .initialBalance(8750.50).interestRate(2.0)
                            .iban(iban)
                            .openingDate(LocalDateTime.of(2023, 11, 5, 14, 30)).owner(owner)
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
    public TestCase accountCurrencyGbp() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create account successfully when currency is GBP"; }
            @Override public String getCategory() { return "Multiple Account Types"; }
            @Override public String getDescription() { return "Creates a BankAccount with GBP currency and expects 201"; }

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
                    var iban = faker.finance().iban();
                    var account = new BankAccountBuilder()
                            .accountNumber(iban)
                            .accountType(AccountType.CHECKING).currency("GBP")
                            .initialBalance(2200.00)
                            .iban(iban).swiftCode(faker.finance().bic())
                            .openingDate(LocalDateTime.of(2021, 7, 19, 11, 0)).owner(owner)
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
    public TestCase accountInactive() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create account successfully when account is set to inactive"; }
            @Override public String getCategory() { return "Multiple Account Types"; }
            @Override public String getDescription() { return "Creates a BankAccount with isActive set to false and expects 201"; }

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
                            .initialBalance(150.00)
                            .isActive(false)
                            .openingDate(LocalDateTime.of(2010, 1, 10, 9, 0)).owner(owner)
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
}
