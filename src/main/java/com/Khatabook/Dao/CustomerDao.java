package com.Khatabook.Dao;

import com.Khatabook.Model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerDao extends JpaRepository<Customer, Integer> {
    Optional<Customer> findByMobileNumber(String moblileNumber);
    Optional<Customer> findByNameAndAddress(String name, String address);
    Optional<Customer> findByNameAndMobileNumber(String name, String moblileNumber);
}
