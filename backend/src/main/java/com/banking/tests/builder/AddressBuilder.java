package com.banking.tests.builder;

import com.banking.tests.model.Address;
import com.banking.tests.model.AddressType;

public class AddressBuilder {

    private final Address address = new Address();

    public AddressBuilder street(String street) {
        address.setStreet(street);
        return this;
    }

    public AddressBuilder city(String city) {
        address.setCity(city);
        return this;
    }

    public AddressBuilder country(String country) {
        address.setCountry(country);
        return this;
    }

    public AddressBuilder zipCode(String zipCode) {
        address.setZipCode(zipCode);
        return this;
    }

    public AddressBuilder addressType(AddressType addressType) {
        address.setAddressType(addressType);
        return this;
    }

    public AddressBuilder buildingNumber(String buildingNumber) {
        address.setBuildingNumber(buildingNumber);
        return this;
    }

    public AddressBuilder state(String state) {
        address.setState(state);
        return this;
    }

    public Address build() {
        return address;
    }
}
