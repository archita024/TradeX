package com.TradeX.tradex.service;
import java.math.BigDecimal;
public interface ChargesCalculator {
    BigDecimal calculateCharges(BigDecimal tradeValue);
}
