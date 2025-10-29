package com.example.Customer_Service.domains.port.outputPort;

import com.example.Customer_Service.domains.model.Customer;

import java.util.List;
import java.util.Optional;

public interface SavedCustomerPort {
    Customer save(Customer customer);
    Optional<Customer> findById(Long id);
    Optional<Customer> findByEmail(String email);
    List<Customer> findAllByVendorId(Long vendorId);
}
