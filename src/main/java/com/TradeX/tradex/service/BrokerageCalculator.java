
package com.TradeX.tradex.service;

import com.TradeX.tradex.config.TradeXProperties;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class BrokerageCalculator implements ChargesCalculator {

    private static final BigDecimal OTHER_FEES_RATE =
            new BigDecimal("0.00005");

    private final BigDecimal brokerageRate;
    private final BigDecimal taxRate;

    public BrokerageCalculator(TradeXProperties properties) {
        this.brokerageRate = properties.charges().brokerageRate();
        this.taxRate = properties.charges().taxRate();
    }

    @Override
    public ChargesBreakdown calculateCharges(BigDecimal tradeValue) {

        if (tradeValue == null || tradeValue.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Trade value cannot be null or negative"
            );
        }

        BigDecimal brokerage = tradeValue
                .multiply(brokerageRate)
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal taxes = brokerage
                .multiply(taxRate)
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal otherFees = tradeValue
                .multiply(OTHER_FEES_RATE)
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal totalCharges = brokerage
                .add(taxes)
                .add(otherFees)
                .setScale(2, RoundingMode.HALF_UP);

        return new ChargesBreakdown(
                brokerage,
                taxes,
                otherFees,
                totalCharges
        );
    }
}
