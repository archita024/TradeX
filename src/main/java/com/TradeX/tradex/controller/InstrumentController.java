package com.TradeX.tradex.controller;

import com.TradeX.tradex.model.Instrument;
import com.TradeX.tradex.service.InstrumentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.TradeX.tradex.service.PriceService;
import com.TradeX.tradex.dto.InstrumentPriceResponse;
import java.math.BigDecimal;
import java.math.RoundingMode;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class InstrumentController {

    private final InstrumentService instrumentService;
    private final PriceService priceService;
    public InstrumentController(
            InstrumentService instrumentService,
            PriceService priceService
    ) {
        this.instrumentService = instrumentService;
        this.priceService = priceService;
    }
    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP");
    }
    @GetMapping("/instruments")
    public List<InstrumentPriceResponse> getInstruments() {

        return instrumentService.getAllInstruments()
                .stream()
                .map(instrument -> {

                    String symbol = instrument.getSymbol();

                    BigDecimal currentPrice = priceService.getPrice(symbol);
                    BigDecimal previousClose = priceService.getPreviousClose(symbol);
                    BigDecimal dayOpen = priceService.getDayOpen(symbol);

                    BigDecimal priceChange =
                            currentPrice.subtract(previousClose);

                    BigDecimal changePercent =
                            priceChange
                                    .divide(previousClose, 4, RoundingMode.HALF_UP)
                                    .multiply(new BigDecimal("100"))
                                    .setScale(2, RoundingMode.HALF_UP);

                    return new InstrumentPriceResponse(
                            instrument.getId(),
                            symbol,
                            instrument.getName(),
                            instrument.getExchange(),
                            currentPrice,
                            previousClose,
                            dayOpen,
                            priceChange,
                            changePercent
                    );
                })
                .toList();
    }
    @GetMapping("/instruments/{id}")
    public Instrument getInstrumentById(@PathVariable Long id) {
        return instrumentService.getInstrumentById(id);
    }
    @PostMapping("/instruments")
    public Instrument createInstrument(@Valid @RequestBody Instrument instrument) {
        return instrumentService.createInstrument(instrument);
    }

    @PutMapping("/instruments/{id}")
    public Instrument updateInstrument(
            @PathVariable Long id,
            @Valid @RequestBody Instrument instrument) {

        return instrumentService.updateInstrument(id, instrument);
    }

    @DeleteMapping("/instruments/{id}")
    public Map<String, String> deleteInstrument(@PathVariable Long id) {

        instrumentService.deleteInstrument(id);

        return Map.of("message", "Instrument deleted successfully");
    }

}