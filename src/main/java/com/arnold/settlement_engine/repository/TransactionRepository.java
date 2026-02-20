package com.arnold.settlement_engine.repository;

import com.arnold.settlement_engine.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}
