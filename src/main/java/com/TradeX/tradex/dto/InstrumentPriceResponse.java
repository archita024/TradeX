package com.TradeX.tradex.dto;

import java.math.BigDecimal;

public record InstrumentPriceResponse(
        Long id,
        String symbol,
        String name,
        String exchange,
        BigDecimal currentPrice,
        BigDecimal previousClose,
        BigDecimal dayOpen,
        BigDecimal priceChange,
        BigDecimal changePercent
) {}