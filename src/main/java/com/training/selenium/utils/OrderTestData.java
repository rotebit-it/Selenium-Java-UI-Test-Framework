package com.training.selenium.utils;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

/**
 * Day 7: Nested JSON test data mapped to a POJO via Jackson.
 * Mirrors an order.json entry with a list of items and a nested address.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class OrderTestData {

    private String customerName;
    private List<String> items;
    private Address address;

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public List<String> getItems() {
        return items;
    }

    public void setItems(List<String> items) {
        this.items = items;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Address {
        private String city;
        private String zipCode;

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }

        public String getZipCode() {
            return zipCode;
        }

        public void setZipCode(String zipCode) {
            this.zipCode = zipCode;
        }
    }

    @Override
    public String toString() {
        return "OrderTestData{customerName='" + customerName + "', items=" + items + ", city=" + (address != null ? address.city : null) + '}';
    }
}
