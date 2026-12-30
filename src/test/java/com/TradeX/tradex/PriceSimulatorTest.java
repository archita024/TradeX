
package com.TradeX.tradex;

import com.TradeX.tradex.service.PriceService;
import com.TradeX.tradex.service.PriceSimulator;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class PriceSimulatorTest {

    @Test
    void sameSeedShouldProduceSamePrices() {
        FakePriceService firstService = new FakePriceService();
        FakePriceService secondService = new FakePriceService();

        PriceSimulator firstSimulator =
                new PriceSimulator(firstService, 42L);

        PriceSimulator secondSimulator =
                new PriceSimulator((PriceService) secondService, 42L);

        firstSimulator.updatePrices();
        secondSimulator.updatePrices();

        assertEquals(firstService.prices, secondService.prices);
    }

    @Test
    void priceShouldNeverFallBelowMinimum() {
        FakePriceService priceService = new FakePriceService();

        priceService.prices.put("TEST", new BigDecimal("0.01"));
        priceService.volatilities.put("TEST", 2.0);

        PriceSimulator simulator =
                new PriceSimulator(priceService, 12345L);

        simulator.updatePrices();

        assertTrue(
                priceService.getPrice("TEST")
                        .compareTo(new BigDecimal("0.01")) >= 0
        );
    }

    @Test
    void simulatorShouldUpdateAllStocks() {
        FakePriceService priceService = new FakePriceService();

        PriceSimulator simulator =
                new PriceSimulator(priceService, 42L);

        Map<String, BigDecimal> originalPrices =
                new HashMap<>(priceService.prices);

        simulator.updatePrices();

        for (String symbol : originalPrices.keySet()) {
            assertNotEquals(
                    originalPrices.get(symbol),
                    priceService.getPrice(symbol)
            );
        }
    }

    // Fake PriceService for testing without a database
    private static class FakePriceService implements PriceService {

        private final Map<String, BigDecimal> prices = new HashMap<>();
        private final Map<String, BigDecimal> previousCloses = new HashMap<>();
        private final Map<String, BigDecimal> dayOpens = new HashMap<>();
        private final Map<String, Double> volatilities = new HashMap<>();

        FakePriceService() {
            prices.put("RELIANCE", new BigDecimal("1000.00"));
            prices.put("TCS", new BigDecimal("2000.00"));
            prices.put("INFY", new BigDecimal("1500.00"));

            for (String symbol : prices.keySet()) {
                previousCloses.put(symbol, prices.get(symbol));
                dayOpens.put(symbol, prices.get(symbol));
                volatilities.put(symbol, 0.005);
            }
        }

        @Override
        public BigDecimal getPrice(String symbol) {
            return prices.get(symbol);
        }

        @Override
        public void updatePrice(String symbol, BigDecimal newPrice) {
            prices.put(symbol, newPrice);
        }

        @Override
        public Set<String> getSymbols() {
            return Set.copyOf(prices.keySet());
        }

        @Override
        public BigDecimal getPreviousClose(String symbol) {
            return previousCloses.get(symbol);
        }

        @Override
        public BigDecimal getDayOpen(String symbol) {
            return dayOpens.get(symbol);
        }

        @Override
        public double getVolatility(String symbol) {
            return volatilities.get(symbol);
        }
    }
}
