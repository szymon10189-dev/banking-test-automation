# Banking API Test Automation

A monorepo demonstrating the **Builder Pattern** applied to API test automation. The backend acts as a self-contained test runner — it spins up a WireMock mock server, builds request payloads using fluent builders, fires them with REST Assured, and exposes the results through a REST API consumed by a React frontend.

---

## Tech Stack

| Layer | Technology |
|---|---|
| Backend | Java 21, Spring Boot 3.3.2, Maven |
| Mock Server | WireMock 3.6.0 |
| HTTP Client | REST Assured 5.4.0 |
| Test Data | Datafaker 2.4.0 |
| Frontend | React 18, Vite, Axios |

---

## Project Structure

```
banking-test-automation/
├── backend/
│   └── src/main/java/com/banking/tests/
│       ├── builder/          # Fluent builders: Person, Address, BankAccount, Transaction
│       ├── model/            # Domain classes and enums
│       ├── mock/             # WireMock configuration (stubs for all endpoints)
│       ├── runner/           # AbstractTestCase base class
│       ├── testcases/
│       │   ├── interfaces/   # TestCase interface
│       │   ├── HappyPathTests.java
│       │   ├── EdgeTests.java
│       │   ├── AccountTests.java
│       │   ├── TransactionTests.java
│       │   ├── NestedBuilderTests.java
│       │   ├── DataVariationTests.java
│       │   └── ValidationTests.java
│       ├── dto/              # TestCaseResult, TestCaseSummary, TestCaseStatus
│       ├── service/          # TestCaseService
│       └── controller/       # TestCaseController (REST API)
└── frontend/
    └── src/
        ├── App.jsx           # State management, API calls, layout
        ├── App.css
        └── components/
            └── TestCaseTable.jsx
```

---

## How to Run

Both the backend and frontend need to be running at the same time. Open two terminals.

**Terminal 1 — Backend**
```bash
cd banking-test-automation/backend
mvn spring-boot:run
```
Starts on `http://localhost:8080`. Also boots WireMock on `http://localhost:8089`.

**Terminal 2 — Frontend**
```bash
cd banking-test-automation/frontend
npm install
npm run dev
```
Starts on `http://localhost:5173`.

Open `http://localhost:5173` in your browser.

---

## REST API

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/test-cases` | List all test cases (supports `?filter=` query param) |
| `POST` | `/api/test-cases/run-all` | Run all 44 test cases and return results |
| `POST` | `/api/test-cases/{name}/run` | Run a single test case by name |

---

## Test Cases (44 total)

| Category | Count | What it covers |
|---|---|---|
| Happy Path | 6 | Person creation with HOME / WORK / BILLING address, full fields, minimal fields |
| Edge Cases | 7 | Min age boundary, max field length, special characters, zero balance, max credit limit, zero fee, very large amount |
| Multiple Account Types | 7 | SAVINGS / CHECKING / BUSINESS account types, USD / EUR / GBP currencies, inactive account |
| Multiple Transaction Types | 8 | TRANSFER / DEPOSIT / WITHDRAWAL / PAYMENT types, PENDING / COMPLETED / FAILED / REVERSED statuses |
| Nested Builder | 3 | 1-level, 2-level and 3-level builder nesting (Account → Person → Address) |
| Data Variations | 9 | Polish / German / French nationality, SINGLE / DIVORCED marital status, SAVINGS + CHECKING for same owner, minimal and large transaction amounts |
| Validation | 4 | Missing firstName (400), invalid email format (400), negative balance (400), missing toAccount on TRANSFER (400) |

---

## Builder Pattern

The Builder Pattern is the core idea of this project. Instead of constructing request payloads with raw maps, JSON strings, or large constructors, every test case assembles its data through fluent, readable builder chains.

### Why Builder Pattern for test automation?

- **Readability** — the test payload reads like a specification, not boilerplate
- **Flexibility** — set only the fields relevant to the test; everything else is omitted cleanly via `@JsonInclude(NON_NULL)`
- **Reusability** — the same builder works across all test categories with different combinations
- **Nested composition** — builders can be nested inside each other, mirroring the actual domain structure

### Single builder

The simplest case — building a `Person` with only the fields that matter for the test:

```java
var person = new PersonBuilder()
        .firstName(faker.name().firstName())
        .lastName(faker.name().lastName())
        .age(faker.number().numberBetween(25, 60))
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
```

### Nested builders (3 levels deep)

Builders compose naturally. A `BankAccountBuilder` accepts a `Person` built inline by a `PersonBuilder`, which in turn accepts an `Address` built inline by an `AddressBuilder`:

```java
var account = new BankAccountBuilder()
        .accountNumber(faker.finance().iban())
        .accountType(AccountType.BUSINESS)
        .currency("EUR")
        .initialBalance(75_000.00)
        .creditLimit(150_000.00)
        .interestRate(2.25)
        .iban(faker.finance().iban())
        .swiftCode(faker.finance().bic())
        .owner(new PersonBuilder()
                .firstName(faker.name().firstName())
                .lastName(faker.name().lastName())
                .email(faker.internet().emailAddress())
                .nationality(faker.nation().nationality())
                .occupation(faker.job().title())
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
```

### Validation test cases — intentionally broken payloads

The same builder approach works for negative scenarios. Only the field under test changes; everything else stays valid:

```java
// Missing firstName — expects 400
var person = new PersonBuilder()
        .lastName("NoFirstName")
        .age(30)
        .email("no.firstname@example.com")
        .nationalId("XX000000001")
        .address(new AddressBuilder()
                .street("Missing Street")
                .city("Nowhere")
                .country("Unknown")
                .zipCode("00-000")
                .addressType(AddressType.HOME)
                .build())
        .build();

// Negative balance — expects 400
var account = new BankAccountBuilder()
        .accountNumber("XX-NEG-BALANCE-001")
        .accountType(AccountType.CHECKING)
        .currency("USD")
        .initialBalance(-500.00)
        .owner(owner)
        .build();
```

### Available builders

| Builder | Key fields |
|---|---|
| `AddressBuilder` | `street`, `buildingNumber`, `city`, `state`, `country`, `zipCode`, `addressType` |
| `PersonBuilder` | `firstName`, `lastName`, `age`, `dateOfBirth`, `email`, `nationalId`, `nationality`, `gender`, `maritalStatus`, `occupation`, `phoneNumber`, `address` |
| `BankAccountBuilder` | `accountNumber`, `accountType`, `currency`, `initialBalance`, `interestRate`, `creditLimit`, `iban`, `swiftCode`, `branch`, `isActive`, `openingDate`, `owner` |
| `TransactionBuilder` | `transactionId`, `amount`, `currency`, `transactionType`, `status`, `timestamp`, `fromAccount`, `toAccount`, `fee`, `reference`, `description` |

