
package com.TradeX.tradex.controller;

import com.TradeX.tradex.service.ChargesCalculator;
import com.TradeX.tradex.service.ChargesBreakdown;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/charges")
public class ChargesController {

    private final ChargesCalculator chargesCalculator;

    public ChargesController(ChargesCalculator chargesCalculator) {
        this.chargesCalculator = chargesCalculator;
    }

    @GetMapping("/preview")
    public ChargesBreakdown previewCharges(
            @RequestParam String side,
            @RequestParam int quantity,
            @RequestParam BigDecimal price
    ) {
        if (!side.equalsIgnoreCase("BUY")
                && !side.equalsIgnoreCase("SELL")) {
            throw new IllegalArgumentException(
                    "Side must be BUY or SELL"
            );
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be greater than zero"
            );
        }

        if (price == null || price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Price must be greater than zero"
            );
        }

        BigDecimal tradeValue = price.multiply(
                BigDecimal.valueOf(quantity)
        );

        return chargesCalculator.calculateCharges(tradeValue);
    }
}
