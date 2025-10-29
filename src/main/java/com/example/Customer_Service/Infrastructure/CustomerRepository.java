package com.example.Customer_Service.Infrastructure;

import com.example.Customer_Service.domains.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer,Long> {
    Optional<Customer> findByEmail(String email);
    List<Customer> findAllByVendorId(Long vendorId);

}
