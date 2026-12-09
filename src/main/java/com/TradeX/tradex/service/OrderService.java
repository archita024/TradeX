package com.TradeX.tradex.service;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

@Service
@Lazy
public class OrderService {

    private final WalletService walletService;

    public OrderService(WalletService walletService) {
        this.walletService = walletService;
    }

    public void placeOrder() {
        walletService.reserveFunds();
        System.out.println("Order placed successfully.");
    }
}
