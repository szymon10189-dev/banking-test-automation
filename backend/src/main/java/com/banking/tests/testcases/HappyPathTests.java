package com.banking.tests.testcases;

import com.banking.tests.dto.TestCaseResult;
import com.banking.tests.runner.AbstractTestCase;

import com.banking.tests.builder.AddressBuilder;
import com.banking.tests.builder.PersonBuilder;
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
public class HappyPathTests {

    private final ObjectMapper objectMapper;
    private final Faker faker = new Faker();

    public HappyPathTests(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Bean
    public TestCase personHappyPathAllFields() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create person successfully when all fields are populated"; }
            @Override public String getCategory() { return "Happy Path"; }
            @Override public String getDescription() { return "Creates a fully populated Person via builder and expects 201"; }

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
                            .phoneNumber(faker.phoneNumber().phoneNumber())
                            .nationality(faker.nation().nationality())
                            .gender(Gender.MALE)
                            .maritalStatus(MaritalStatus.MARRIED)
                            .occupation(faker.job().title())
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
    public TestCase personHappyPathHomeAddress() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create person successfully when address type is HOME"; }
            @Override public String getCategory() { return "Happy Path"; }
            @Override public String getDescription() { return "Creates a Person with HOME address type and expects 201"; }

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
    public TestCase personHappyPathWorkAddress() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create person successfully when address type is WORK"; }
            @Override public String getCategory() { return "Happy Path"; }
            @Override public String getDescription() { return "Creates a Person with WORK address type and expects 201"; }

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
    public TestCase personHappyPathBillingAddress() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create person successfully when address type is BILLING"; }
            @Override public String getCategory() { return "Happy Path"; }
            @Override public String getDescription() { return "Creates a Person with BILLING address type and expects 201"; }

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
                            .address(new AddressBuilder()
                                    .street(faker.address().streetName())
                                    .buildingNumber(faker.address().buildingNumber())
                                    .city(faker.address().city())
                                    .country(faker.address().country())
                                    .zipCode(faker.address().zipCode())
                                    .addressType(AddressType.BILLING)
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
    public TestCase personHappyPathMarriedOccupation() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create person successfully when marital status is MARRIED and occupation is set"; }
            @Override public String getCategory() { return "Happy Path"; }
            @Override public String getDescription() { return "Creates a married Person with occupation and expects 201"; }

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
                            .gender(Gender.MALE)
                            .maritalStatus(MaritalStatus.MARRIED)
                            .occupation(faker.job().title())
                            .phoneNumber(faker.phoneNumber().phoneNumber())
                            .nationality(faker.nation().nationality())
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
    public TestCase personHappyPathMinimal() {
        return new AbstractTestCase(objectMapper) {
            @Override public String getName() { return "Should create person successfully when only required fields are provided"; }
            @Override public String getCategory() { return "Happy Path"; }
            @Override public String getDescription() { return "Creates a Person with only required fields and expects 201"; }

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
}
