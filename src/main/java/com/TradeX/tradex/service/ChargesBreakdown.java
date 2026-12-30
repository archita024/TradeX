
package com.TradeX.tradex.service;

import java.math.BigDecimal;

public record ChargesBreakdown(
        BigDecimal brokerage,
        BigDecimal taxes,
        BigDecimal otherFees,
        BigDecimal totalCharges
) {}
