package com.arnold.settlement_engine.repository;

import com.arnold.settlement_engine.entity.Merchant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MerchantRepository extends JpaRepository<Merchant, Long> {
}
