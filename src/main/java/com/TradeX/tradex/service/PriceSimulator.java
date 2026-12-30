
package com.TradeX.tradex.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.util.Random;
import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class PriceSimulator {

    private static final BigDecimal MIN_PRICE =
            new BigDecimal("0.01");

    private final PriceService priceService;
    private final Random random;

    public PriceSimulator(
            PriceService priceService,
            @Value("${tradex.simulator.random-seed:#{null}}") Long seed
    ) {
        this.priceService = priceService;
        this.random = (seed != null) ? new Random(seed) : new Random();
    }

    @PostConstruct
    public void startSimulator() {
        System.out.println("Price simulator started.");
    }

    // Spring runs this method every 5 seconds.
    // First execution happens 2 seconds after startup.
    @Scheduled(initialDelay = 2000, fixedRate = 5000)
    public void updatePrices() {

        for (String symbol : priceService.getSymbols().stream().sorted().toList()) {

            // Get the current stock price.
            BigDecimal currentPrice = priceService.getPrice(symbol);

            // Get the volatility assigned to this stock.
            double volatility = priceService.getVolatility(symbol);

            // Generate a random percentage change.
            double changePercent = random.nextDouble(
                    -volatility,
                    volatility
            );

            // Convert percentage change into a price multiplier.
            BigDecimal multiplier =
                    BigDecimal.valueOf(1 + changePercent);

            // Calculate the updated price.
            BigDecimal updatedPrice = currentPrice
                    .multiply(multiplier)
                    .setScale(2, RoundingMode.HALF_UP);

            // Prevent the price from falling below ₹0.01.
            if (updatedPrice.compareTo(MIN_PRICE) < 0) {
                updatedPrice = MIN_PRICE;
            }

            // Update the price in memory.
            priceService.updatePrice(symbol, updatedPrice);
        }

        System.out.println("Stock prices updated.");
    }

    @PreDestroy
    public void stopSimulator() {
        System.out.println("Price simulator stopped.");
    }
}
