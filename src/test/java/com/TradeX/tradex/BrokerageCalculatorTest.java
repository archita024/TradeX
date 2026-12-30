
package com.TradeX.tradex;

import com.TradeX.tradex.config.TradeXProperties;
import com.TradeX.tradex.service.BrokerageCalculator;
import com.TradeX.tradex.service.ChargesBreakdown;
import com.TradeX.tradex.service.ChargesCalculator;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalTime;
import java.time.ZoneId;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BrokerageCalculatorTest {

    private BrokerageCalculator createCalculator() {
        TradeXProperties properties = new TradeXProperties(
                new TradeXProperties.Wallet(new BigDecimal("1000000.00")),
                new TradeXProperties.Charges(
                        new BigDecimal("0.0003"),
                        new BigDecimal("0.18")
                ),
                new TradeXProperties.Market(
                        LocalTime.of(9, 15),
                        LocalTime.of(15, 30),
                        ZoneId.of("Asia/Kolkata")
                )
        );

        return new BrokerageCalculator(properties);
    }

    @Test
    void shouldCalculateChargesCorrectly() {

        BrokerageCalculator calculator = createCalculator();

        ChargesBreakdown result = calculator.calculateCharges(
                new BigDecimal("10000")
        );

        assertEquals(new BigDecimal("3.00"), result.brokerage());
        assertEquals(new BigDecimal("0.54"), result.taxes());
        assertEquals(new BigDecimal("0.50"), result.otherFees());
        assertEquals(new BigDecimal("4.04"), result.totalCharges());
    }
    @Test
    void shouldCalculateChargesFor25000TradeValue() {

        BrokerageCalculator calculator = createCalculator();

        ChargesBreakdown result = calculator.calculateCharges(
                new BigDecimal("25000")
        );

        assertEquals(new BigDecimal("7.50"), result.brokerage());
        assertEquals(new BigDecimal("1.35"), result.taxes());
        assertEquals(new BigDecimal("1.25"), result.otherFees());
        assertEquals(new BigDecimal("10.10"), result.totalCharges());
    }
    @Test
    void shouldRejectNegativeTradeValue() {

        BrokerageCalculator calculator = createCalculator();

        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateCharges(new BigDecimal("-100"))
        );
    }
    
}
