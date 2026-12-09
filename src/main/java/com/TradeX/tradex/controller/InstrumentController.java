package com.TradeX.tradex.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.TradeX.tradex.service.PriceService;
import java.util.*;
@RestController
@RequestMapping("/api")
public class InstrumentController {

    private final PriceService priceService;

    public InstrumentController(PriceService priceService) {
        this.priceService = priceService;
    }

    @GetMapping("/health")
   public Map<String, String> health() { //checks whether the backend is running.

        return Map.of("status", "UP");
    }
    @GetMapping("/instruments")
    public List<Map<String, Object>> getInstruments() { //returns the hardcoded stock list.

        return List.of(
                Map.of(
                        "symbol", "RELIANCE",
                        "name", "Reliance Industries",
                        "exchange", "NSE",
                        "price", priceService.getPrice("RELIANCE")
                ),
                Map.of(
                        "symbol", "TCS",
                        "name", "Tata Consultancy Services",
                        "exchange", "NSE",
                        "price",  priceService.getPrice("TCS")
                ),
                Map.of(
                        "symbol", "INFY",
                        "name", "Infosys",
                        "exchange", "NSE",
                        "price", priceService.getPrice("INFY")
                )
        );
    }
}
