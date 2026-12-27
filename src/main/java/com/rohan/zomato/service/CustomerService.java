package com.rohan.zomato.service;

import java.util.List;

import com.rohan.zomato.dto.request.CustomerRequest;
import com.rohan.zomato.dto.response.CustomerResponse;

public interface CustomerService {

    CustomerResponse createCustomer(CustomerRequest request);

    CustomerResponse getCustomerById(Long id);

    List<CustomerResponse> getAllCustomers();

    CustomerResponse updateCustomer(Long id, CustomerRequest request);

    void deleteCustomer(Long id);
}