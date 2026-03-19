package com.examly.service;

import com.examly.entity.Customer;
import com.examly.exception.CustomerAlreadyExistsException;

public interface CustomerDAO {
    boolean addCustomer(Customer customer) throws CustomerAlreadyExistsException;
    Customer getCustomerById(int customerId);
}
