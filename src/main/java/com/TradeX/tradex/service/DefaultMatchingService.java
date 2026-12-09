package com.TradeX.tradex.service;

import org.springframework.stereotype.Service;

@Service
public class DefaultMatchingService implements MatchingService{

    @Override
    public boolean canMatch(String symbol) {
        return symbol.equals("RELIANCE")
                || symbol.equals("TCS")
                || symbol.equals("INFY");
    }
}
