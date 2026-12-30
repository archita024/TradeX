
package com.TradeX.tradex.service;

import com.TradeX.tradex.model.Instrument;
import com.TradeX.tradex.repository.InstrumentRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class DefaultPriceService implements PriceService {

    private final InstrumentRepository instrumentRepository;

    private final Map<String, BigDecimal> prices = new ConcurrentHashMap<>();
    private final Map<String, BigDecimal> previousCloses = new ConcurrentHashMap<>();
    private final Map<String, BigDecimal> dayOpens = new ConcurrentHashMap<>();
    private final Map<String, Double> volatilities = new ConcurrentHashMap<>();

    public DefaultPriceService(InstrumentRepository instrumentRepository) {
        this.instrumentRepository = instrumentRepository;
    }

    @PostConstruct
    public void loadStocksFromDatabase() {

        for (Instrument instrument : instrumentRepository.findByDeletedFalse()) {

            String symbol = instrument.getSymbol();

            prices.put(symbol, instrument.getCurrentPrice());
            previousCloses.put(symbol, instrument.getPreviousClose());
            dayOpens.put(symbol, instrument.getDayOpen());

            // Assign a stable volatility between 0.3% and 0.8%.
            double volatility = 0.003 +
                    (Math.floorMod(symbol.hashCode(), 6) * 0.001);

            volatilities.put(symbol, volatility);
        }

        System.out.println("Stocks loaded into price simulator: " + prices.size());
    }

    @Override
    public BigDecimal getPrice(String symbol) {
        BigDecimal price = prices.get(symbol);

        if (price == null) {
            throw new IllegalArgumentException("Stock not found: " + symbol);
        }

        return price;
    }

    @Override
    public void updatePrice(String symbol, BigDecimal newPrice) {
        if (!prices.containsKey(symbol)) {
            throw new IllegalArgumentException("Stock not found: " + symbol);
        }

        prices.put(symbol, newPrice);
    }

    @Override
    public Set<String> getSymbols() {
        return Set.copyOf(prices.keySet());
    }

    @Override
    public BigDecimal getPreviousClose(String symbol) {
        BigDecimal previousClose = previousCloses.get(symbol);

        if (previousClose == null) {
            throw new IllegalArgumentException("Stock not found: " + symbol);
        }

        return previousClose;
    }

    @Override
    public BigDecimal getDayOpen(String symbol) {
        BigDecimal dayOpen = dayOpens.get(symbol);

        if (dayOpen == null) {
            throw new IllegalArgumentException("Stock not found: " + symbol);
        }

        return dayOpen;
    }

    @Override
    public double getVolatility(String symbol) {
        Double volatility = volatilities.get(symbol);

        if (volatility == null) {
            throw new IllegalArgumentException("Stock not found: " + symbol);
        }

        return volatility;
    }
}
