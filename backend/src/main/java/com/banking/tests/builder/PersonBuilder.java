package com.banking.tests.builder;

import com.banking.tests.model.Address;
import com.banking.tests.model.Gender;
import com.banking.tests.model.MaritalStatus;
import com.banking.tests.model.Person;

import java.time.LocalDateTime;

public class PersonBuilder {

    private final Person person = new Person();

    public PersonBuilder firstName(String firstName) {
        person.setFirstName(firstName);
        return this;
    }

    public PersonBuilder lastName(String lastName) {
        person.setLastName(lastName);
        return this;
    }

    public PersonBuilder age(int age) {
        person.setAge(age);
        return this;
    }

    public PersonBuilder dateOfBirth(LocalDateTime dateOfBirth) {
        person.setDateOfBirth(dateOfBirth);
        return this;
    }

    public PersonBuilder email(String email) {
        person.setEmail(email);
        return this;
    }

    public PersonBuilder nationalId(String nationalId) {
        person.setNationalId(nationalId);
        return this;
    }

    public PersonBuilder address(Address address) {
        person.setAddress(address);
        return this;
    }

    public PersonBuilder phoneNumber(String phoneNumber) {
        person.setPhoneNumber(phoneNumber);
        return this;
    }

    public PersonBuilder nationality(String nationality) {
        person.setNationality(nationality);
        return this;
    }

    public PersonBuilder gender(Gender gender) {
        person.setGender(gender);
        return this;
    }

    public PersonBuilder maritalStatus(MaritalStatus maritalStatus) {
        person.setMaritalStatus(maritalStatus);
        return this;
    }

    public PersonBuilder occupation(String occupation) {
        person.setOccupation(occupation);
        return this;
    }

    public Person build() {
        return person;
    }
}
