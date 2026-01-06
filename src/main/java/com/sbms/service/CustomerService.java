package com.sbms.service;

import com.sbms.model.Customer;
import java.util.ArrayList;
import java.util.List;

public class CustomerService {

    private List<Customer> customers = new ArrayList<>();

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public List<Customer> getAllCustomers() {
        return customers;
    }

    public boolean isEmpty() {
        return customers.isEmpty();
    }
}
