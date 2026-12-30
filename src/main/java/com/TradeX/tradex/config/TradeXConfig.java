package com.TradeX.tradex.config;

import com.TradeX.tradex.service.BrokerageCalculator;
import com.TradeX.tradex.service.ChargesCalculator;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;

@Configuration
public class TradeXConfig {

    @Bean
    public ChargesCalculator chargesCalculator(TradeXProperties properties) {
        return new BrokerageCalculator(properties);
    }

    @Bean
    public Clock clock() {
        return Clock.systemDefaultZone();
    }
}