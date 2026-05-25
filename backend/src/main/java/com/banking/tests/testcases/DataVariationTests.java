package com.banking.tests.testcases;

import com.banking.tests.dto.TestCaseResult;
import com.banking.tests.runner.AbstractTestCase;

import com.banking.tests.builder.AddressBuilder;
import com.banking.tests.builder.BankAccountBuilder;
import com.banking.tests.builder.PersonBuilder;
import com.banking.tests.builder.TransactionBuilder;
import com.banking.tests.model.AccountType;
import com.banking.tests.model.AddressType;
import com.banking.tests.model.MaritalStatus;
import com.banking.tests.model.TransactionStatus;
import com.banking.tests.model.TransactionType;
import com.banking.tests.testcases.interfaces.TestCase;
import com.fasterxml.jackson.databind.ObjectMapper;
import net.datafaker.Faker;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

@Configuration
public class DataVariationTests {

    private final ObjectMapper objectMapper;
    private final Faker faker = new Faker();

    public DataVariationTests(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Bean
    public TestCase variationPersonNationalityPolish() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create person successfully when nationality is Polish"; }
            @Override public String getCategory() { return "Data Variations"; }
            @Override public String getDescription() { return "Creates a Person with Polish nationality and expects 201"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var person = new PersonBuilder()
                            .firstName(faker.name().firstName())
                            .lastName(faker.name().lastName())
                            .age(faker.number().numberBetween(25, 60))
                            .dateOfBirth(LocalDateTime.of(faker.number().numberBetween(1965, 1999), faker.number().numberBetween(1, 12), faker.number().numberBetween(1, 28), 0, 0))
                            .email(faker.internet().emailAddress())
                            .nationalId(faker.idNumber().valid())
                            .nationality("Polish")
                            .phoneNumber(faker.phoneNumber().phoneNumber())
                            .address(new AddressBuilder()
                                    .street(faker.address().streetName())
                                    .buildingNumber(faker.address().buildingNumber())
                                    .city(faker.address().city())
                                    .state(faker.address().state())
                                    .country("Poland")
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
    public TestCase variationPersonNationalityGerman() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create person successfully when nationality is German"; }
            @Override public String getCategory() { return "Data Variations"; }
            @Override public String getDescription() { return "Creates a Person with German nationality and expects 201"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var person = new PersonBuilder()
                            .firstName(faker.name().firstName())
                            .lastName(faker.name().lastName())
                            .age(faker.number().numberBetween(25, 60))
                            .dateOfBirth(LocalDateTime.of(faker.number().numberBetween(1965, 1999), faker.number().numberBetween(1, 12), faker.number().numberBetween(1, 28), 0, 0))
                            .email(faker.internet().emailAddress())
                            .nationalId(faker.idNumber().valid())
                            .nationality("German")
                            .phoneNumber(faker.phoneNumber().phoneNumber())
                            .address(new AddressBuilder()
                                    .street(faker.address().streetName())
                                    .buildingNumber(faker.address().buildingNumber())
                                    .city(faker.address().city())
                                    .state(faker.address().state())
                                    .country("Germany")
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
    public TestCase variationPersonNationalityFrench() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create person successfully when nationality is French"; }
            @Override public String getCategory() { return "Data Variations"; }
            @Override public String getDescription() { return "Creates a Person with French nationality and expects 201"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var person = new PersonBuilder()
                            .firstName(faker.name().firstName())
                            .lastName(faker.name().lastName())
                            .age(faker.number().numberBetween(25, 60))
                            .dateOfBirth(LocalDateTime.of(faker.number().numberBetween(1965, 1999), faker.number().numberBetween(1, 12), faker.number().numberBetween(1, 28), 0, 0))
                            .email(faker.internet().emailAddress())
                            .nationalId(faker.idNumber().valid())
                            .nationality("French")
                            .phoneNumber(faker.phoneNumber().phoneNumber())
                            .address(new AddressBuilder()
                                    .street(faker.address().streetName())
                                    .buildingNumber(faker.address().buildingNumber())
                                    .city(faker.address().city())
                                    .country("France")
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
    public TestCase variationPersonMaritalSingle() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create person successfully when marital status is SINGLE"; }
            @Override public String getCategory() { return "Data Variations"; }
            @Override public String getDescription() { return "Creates a Person with SINGLE marital status and expects 201"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var person = new PersonBuilder()
                            .firstName(faker.name().firstName())
                            .lastName(faker.name().lastName())
                            .age(faker.number().numberBetween(18, 35))
                            .dateOfBirth(LocalDateTime.of(faker.number().numberBetween(1990, 2006), faker.number().numberBetween(1, 12), faker.number().numberBetween(1, 28), 0, 0))
                            .email(faker.internet().emailAddress())
                            .nationalId(faker.idNumber().valid())
                            .maritalStatus(MaritalStatus.SINGLE)
                            .occupation(faker.job().title())
                            .address(new AddressBuilder()
                                    .street(faker.address().streetName())
                                    .buildingNumber(faker.address().buildingNumber())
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
    public TestCase variationPersonMaritalDivorced() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create person successfully when marital status is DIVORCED"; }
            @Override public String getCategory() { return "Data Variations"; }
            @Override public String getDescription() { return "Creates a Person with DIVORCED marital status and expects 201"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var person = new PersonBuilder()
                            .firstName(faker.name().firstName())
                            .lastName(faker.name().lastName())
                            .age(faker.number().numberBetween(35, 65))
                            .dateOfBirth(LocalDateTime.of(faker.number().numberBetween(1960, 1989), faker.number().numberBetween(1, 12), faker.number().numberBetween(1, 28), 0, 0))
                            .email(faker.internet().emailAddress())
                            .nationalId(faker.idNumber().valid())
                            .maritalStatus(MaritalStatus.DIVORCED)
                            .occupation(faker.job().title())
                            .address(new AddressBuilder()
                                    .street(faker.address().streetName())
                                    .buildingNumber(faker.address().buildingNumber())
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
    public TestCase variationAccountMultiTypeSavings() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create savings account successfully for same owner as checking variation"; }
            @Override public String getCategory() { return "Data Variations"; }
            @Override public String getDescription() { return "Creates a SAVINGS BankAccount for the same base person as the CHECKING variation and expects 201"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var account = new BankAccountBuilder()
                            .accountNumber(faker.finance().iban())
                            .accountType(AccountType.SAVINGS).currency("EUR")
                            .initialBalance(10_000.00).interestRate(2.5)
                            .openingDate(LocalDateTime.of(2022, 4, 1, 10, 0))
                            .owner(basePerson())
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
    public TestCase variationAccountMultiTypeChecking() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create checking account successfully for same owner as savings variation"; }
            @Override public String getCategory() { return "Data Variations"; }
            @Override public String getDescription() { return "Creates a CHECKING BankAccount for the same base person as the SAVINGS variation and expects 201"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var account = new BankAccountBuilder()
                            .accountNumber(faker.finance().iban())
                            .accountType(AccountType.CHECKING).currency("EUR")
                            .initialBalance(2_500.00).interestRate(0.0)
                            .openingDate(LocalDateTime.of(2022, 4, 1, 10, 30))
                            .owner(basePerson())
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
    public TestCase variationTransactionAmountSmall() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create transaction successfully when amount is minimal"; }
            @Override public String getCategory() { return "Data Variations"; }
            @Override public String getDescription() { return "Creates a Transaction with a small amount (0.01) and expects 201"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var transaction = new TransactionBuilder()
                            .transactionId(faker.numerify("TXN-######-###"))
                            .amount(0.01).currency("USD")
                            .transactionType(TransactionType.TRANSFER).status(TransactionStatus.COMPLETED)
                            .timestamp(LocalDateTime.of(2024, 11, 1, 10, 0))
                            .fromAccount(faker.numerify("ACC-######"))
                            .toAccount(faker.numerify("ACC-######"))
                            .fee(0.0).description("Minimum amount transfer test")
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
    public TestCase variationTransactionAmountLarge() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create transaction successfully when amount is large"; }
            @Override public String getCategory() { return "Data Variations"; }
            @Override public String getDescription() { return "Creates a Transaction with a large amount (500000.00) and expects 201"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var transaction = new TransactionBuilder()
                            .transactionId(faker.numerify("TXN-######-###"))
                            .amount(500_000.00).currency("EUR")
                            .transactionType(TransactionType.TRANSFER).status(TransactionStatus.PENDING)
                            .timestamp(LocalDateTime.of(2024, 12, 1, 9, 0))
                            .fromAccount(faker.numerify("ACC-######"))
                            .toAccount(faker.numerify("ACC-######"))
                            .fee(150.00).reference(faker.numerify("REF-######-####"))
                            .description("Large corporate transfer")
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

    private com.banking.tests.model.Person basePerson() {
        return new PersonBuilder()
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
    }
}
