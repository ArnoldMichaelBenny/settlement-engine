package com.arnold.settlement_engine.repository;

import com.arnold.settlement_engine.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
