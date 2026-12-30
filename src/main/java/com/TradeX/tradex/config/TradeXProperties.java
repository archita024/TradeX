
package com.TradeX.tradex.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalTime;
import java.time.ZoneId;

@Validated
@ConfigurationProperties(prefix = "tradex")
public record TradeXProperties(

        @NotNull
        @Valid
        Wallet wallet,

        @NotNull
        @Valid
        Charges charges,

        @NotNull
        @Valid
        Market market

) {
    public record Wallet(
            @NotNull
            @DecimalMin("0.0")
            BigDecimal startingBalance
    ) {}

    public record Charges(
            @NotNull @DecimalMin("0.0") BigDecimal brokerageRate,
            @NotNull @DecimalMin("0.0") BigDecimal taxRate
    ) {}

    public record Market(
            @NotNull LocalTime openTime,
            @NotNull LocalTime closeTime,
            @NotNull ZoneId timezone
    ) {}
}
