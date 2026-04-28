package com.example.fullstackapp;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    // import in all CRUD methods
    public List<Customer> findByName(String name);
    public List<Customer> deleteByName(String name);
}
