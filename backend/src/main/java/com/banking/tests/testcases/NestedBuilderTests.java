package com.banking.tests.testcases;

import com.banking.tests.dto.TestCaseResult;
import com.banking.tests.runner.AbstractTestCase;

import com.banking.tests.builder.AddressBuilder;
import com.banking.tests.builder.BankAccountBuilder;
import com.banking.tests.builder.PersonBuilder;
import com.banking.tests.model.AccountType;
import com.banking.tests.model.AddressType;
import com.banking.tests.model.Gender;
import com.banking.tests.model.MaritalStatus;
import com.banking.tests.testcases.interfaces.TestCase;
import com.fasterxml.jackson.databind.ObjectMapper;
import net.datafaker.Faker;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

@Configuration
public class NestedBuilderTests {

    private final ObjectMapper objectMapper;
    private final Faker faker = new Faker();

    public NestedBuilderTests(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Bean
    public TestCase nestedPersonFullAddress() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create person successfully using nested address builder"; }
            @Override public String getCategory() { return "Nested Builder"; }
            @Override public String getDescription() { return "Demonstrates Person built with a fully chained inline AddressBuilder and expects 201"; }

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
                            .nationality(faker.nation().nationality())
                            .gender(Gender.MALE)
                            .phoneNumber(faker.phoneNumber().phoneNumber())
                            .address(new AddressBuilder()
                                    .street(faker.address().streetName())
                                    .buildingNumber(faker.address().buildingNumber())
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
    public TestCase nestedAccountWithOwner() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create account successfully using nested person builder for owner"; }
            @Override public String getCategory() { return "Nested Builder"; }
            @Override public String getDescription() { return "Demonstrates BankAccountBuilder with an inline PersonBuilder for the owner field and expects 201"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var account = new BankAccountBuilder()
                            .accountNumber(faker.finance().iban())
                            .accountType(AccountType.SAVINGS).currency("EUR")
                            .initialBalance(4200.00).interestRate(1.8)
                            .openingDate(LocalDateTime.of(2023, 6, 1, 9, 0))
                            .owner(new PersonBuilder()
                                    .firstName(faker.name().firstName())
                                    .lastName(faker.name().lastName())
                                    .age(faker.number().numberBetween(25, 60))
                                    .dateOfBirth(LocalDateTime.of(faker.number().numberBetween(1965, 1999), faker.number().numberBetween(1, 12), faker.number().numberBetween(1, 28), 0, 0))
                                    .email(faker.internet().emailAddress())
                                    .nationalId(faker.idNumber().valid())
                                    .address(new AddressBuilder()
                                            .street(faker.address().streetName())
                                            .buildingNumber(faker.address().buildingNumber())
                                            .city(faker.address().city())
                                            .country(faker.address().country())
                                            .zipCode(faker.address().zipCode())
                                            .addressType(AddressType.HOME)
                                            .build())
                                    .build())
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
    public TestCase nestedAccountOwnerWithAddress() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create account successfully using three level nested builders"; }
            @Override public String getCategory() { return "Nested Builder"; }
            @Override public String getDescription() { return "Demonstrates 3-level builder nesting: BankAccountBuilder → PersonBuilder → AddressBuilder and expects 201"; }

            @Override
            public TestCaseResult execute() {
                return run(result -> {
                    var iban = faker.finance().iban();
                    var account = new BankAccountBuilder()
                            .accountNumber(iban)
                            .accountType(AccountType.BUSINESS).currency("EUR")
                            .initialBalance(75_000.00).creditLimit(150_000.00).interestRate(2.25)
                            .iban(iban).swiftCode(faker.finance().bic()).branch(faker.address().city() + " Central")
                            .openingDate(LocalDateTime.of(2021, 1, 15, 8, 30))
                            .owner(new PersonBuilder()
                                    .firstName(faker.name().firstName())
                                    .lastName(faker.name().lastName())
                                    .age(faker.number().numberBetween(30, 55))
                                    .dateOfBirth(LocalDateTime.of(faker.number().numberBetween(1970, 1994), faker.number().numberBetween(1, 12), faker.number().numberBetween(1, 28), 0, 0))
                                    .email(faker.internet().emailAddress())
                                    .nationalId(faker.idNumber().valid())
                                    .nationality(faker.nation().nationality())
                                    .gender(Gender.FEMALE)
                                    .maritalStatus(MaritalStatus.MARRIED)
                                    .occupation(faker.job().title())
                                    .phoneNumber(faker.phoneNumber().phoneNumber())
                                    .address(new AddressBuilder()
                                            .street(faker.address().streetName())
                                            .buildingNumber(faker.address().buildingNumber())
                                            .city(faker.address().city())
                                            .state(faker.address().state())
                                            .country(faker.address().country())
                                            .zipCode(faker.address().zipCode())
                                            .addressType(AddressType.WORK)
                                            .build())
                                    .build())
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
