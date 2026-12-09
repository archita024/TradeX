
package com.TradeX.tradex.service;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap; //Allows safe access when multiple threads read or update prices.

@Service
public class DefaultPriceService implements PriceService {

    private final Map<String, BigDecimal> prices = new ConcurrentHashMap<>();

    @PostConstruct
    public void loadDemoStocks() { //	Adds a stock and its starting price.
        prices.put("RELIANCE", new BigDecimal("1450.50"));
        prices.put("TCS", new BigDecimal("3200.00"));
        prices.put("INFY", new BigDecimal("1550.75"));

        System.out.println("Demo stocks loaded.");
    }

    @Override
    public BigDecimal getPrice(String symbol) {
        BigDecimal price = prices.get(symbol); //Retrieves a stock's current price.

        if (price == null) {
            throw new IllegalArgumentException("Stock not found: " + symbol);
        }

        return price;
    }

    @Override
    public void updatePrice(String symbol, BigDecimal newPrice) {
        if (!prices.containsKey(symbol)) { //Checks whether the stock exists.
            throw new IllegalArgumentException("Stock not found: " + symbol);
        }

        prices.put(symbol, newPrice);
    }

    @Override
    public Set<String> getSymbols() {
        return Set.copyOf(prices.keySet()); //Returns a snapshot of the available stock symbols.
    }
}
