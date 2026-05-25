package com.banking.tests.builder;

import com.banking.tests.model.AccountType;
import com.banking.tests.model.BankAccount;
import com.banking.tests.model.Person;

import java.time.LocalDateTime;

public class BankAccountBuilder {

    private final BankAccount account = new BankAccount();

    public BankAccountBuilder() {
        account.setActive(true);
    }

    public BankAccountBuilder accountNumber(String accountNumber) {
        account.setAccountNumber(accountNumber);
        return this;
    }

    public BankAccountBuilder accountType(AccountType accountType) {
        account.setAccountType(accountType);
        return this;
    }

    public BankAccountBuilder currency(String currency) {
        account.setCurrency(currency);
        return this;
    }

    public BankAccountBuilder initialBalance(double initialBalance) {
        account.setInitialBalance(initialBalance);
        return this;
    }

    public BankAccountBuilder isActive(boolean isActive) {
        account.setActive(isActive);
        return this;
    }

    public BankAccountBuilder openingDate(LocalDateTime openingDate) {
        account.setOpeningDate(openingDate);
        return this;
    }

    public BankAccountBuilder owner(Person owner) {
        account.setOwner(owner);
        return this;
    }

    public BankAccountBuilder iban(String iban) {
        account.setIban(iban);
        return this;
    }

    public BankAccountBuilder swiftCode(String swiftCode) {
        account.setSwiftCode(swiftCode);
        return this;
    }

    public BankAccountBuilder creditLimit(double creditLimit) {
        account.setCreditLimit(creditLimit);
        return this;
    }

    public BankAccountBuilder interestRate(double interestRate) {
        account.setInterestRate(interestRate);
        return this;
    }

    public BankAccountBuilder branch(String branch) {
        account.setBranch(branch);
        return this;
    }

    public BankAccount build() {
        return account;
    }
}
