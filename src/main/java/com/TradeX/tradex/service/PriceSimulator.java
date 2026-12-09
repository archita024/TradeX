package com.TradeX.tradex.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

@Component
public class PriceSimulator {
    private final PriceService priceService;

    private final ScheduledExecutorService scheduler =
            Executors.newSingleThreadScheduledExecutor();

    public PriceSimulator(PriceService priceService) {
        this.priceService = priceService;
    }
//The scheduler means:
//- Wait 2 seconds before the first update.
//- Run updatePrices() every 5 seconds afterward.
    @PostConstruct
    public void startSimulator() {
        scheduler.scheduleAtFixedRate(
                this::updatePrices,
                2,
                5,
                TimeUnit.SECONDS
        );

        System.out.println("Price simulator started.");
    }
//It takes each stock, reads its price, generates a random movement between
// approximately -1% and +1%,calculates the new price, and saves it.
    private void updatePrices() {
        for (String symbol : priceService.getSymbols()) {

            BigDecimal currentPrice = priceService.getPrice(symbol);

            double changePercent =
                    ThreadLocalRandom.current().nextDouble(-0.01, 0.01);

            BigDecimal multiplier =
                    BigDecimal.valueOf(1 + changePercent);

            BigDecimal updatedPrice = currentPrice
                    .multiply(multiplier)
                    .setScale(2, RoundingMode.HALF_UP);

            if (updatedPrice.signum() > 0) {
                priceService.updatePrice(symbol, updatedPrice);
            }
        }
    }

    @PreDestroy
    public void stopSimulator() {
        scheduler.shutdownNow();
        System.out.println("Price simulator stopped.");
    }
}
