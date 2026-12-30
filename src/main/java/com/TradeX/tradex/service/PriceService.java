
package com.TradeX.tradex.service;

import java.math.BigDecimal;
import java.util.Set;

public interface PriceService {

    BigDecimal getPrice(String symbol);

    void updatePrice(String symbol, BigDecimal newPrice);

    Set<String> getSymbols();

    BigDecimal getPreviousClose(String symbol);

    BigDecimal getDayOpen(String symbol);

    double getVolatility(String symbol);
}
