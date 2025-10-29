package com.example.Customer_Service.domains.port.inputPort;

import com.example.Customer_Service.domains.model.Customer;

import java.util.List;
import java.util.Optional;

public interface CustomerUseCase {
    Customer registerCustomer(Customer customer);
    Customer updateCustomer(Long id, Customer updated);
    Optional<Customer> getCustomerByEmail(String email);
    List<Customer> findCustomerByVendorId(Long vendorId);

}
