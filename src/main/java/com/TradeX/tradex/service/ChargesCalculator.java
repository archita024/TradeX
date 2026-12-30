
package com.TradeX.tradex.service;

import java.math.BigDecimal;

public interface ChargesCalculator {

    ChargesBreakdown calculateCharges(BigDecimal tradeValue);

}
