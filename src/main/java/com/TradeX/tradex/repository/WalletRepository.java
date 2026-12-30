package com.TradeX.tradex.repository;

import com.TradeX.tradex.model.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WalletRepository extends JpaRepository<Wallet, Long> {
}