package com.TradeX.tradex.service;

import org.springframework.stereotype.Service;

@Service
public class WalletService {
    public WalletService() {
    }
    public void reserveFunds() {
        System.out.println("Reserving virtual funds...");
    }
}
