package com.TradeX.tradex.service;
import java.math.BigDecimal;
import java.math.RoundingMode;
public class BrokerageCalculator implements ChargesCalculator{
    private static final BigDecimal BROKERAGE_RATE =
            new BigDecimal("0.0003");

    @Override
    public BigDecimal calculateCharges(BigDecimal tradeValue) {

        if (tradeValue == null || tradeValue.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Trade value cannot be null or negative"
            );
        }

        return tradeValue
                .multiply(BROKERAGE_RATE)
                .setScale(2, RoundingMode.HALF_UP);
    }
}
