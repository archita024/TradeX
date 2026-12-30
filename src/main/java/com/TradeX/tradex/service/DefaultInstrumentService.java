package com.TradeX.tradex.service;

import com.TradeX.tradex.model.Instrument;
import com.TradeX.tradex.repository.InstrumentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DefaultInstrumentService implements InstrumentService {

    private final InstrumentRepository instrumentRepository;

    public DefaultInstrumentService(InstrumentRepository instrumentRepository) {
        this.instrumentRepository = instrumentRepository;
    }

    @Override
    public List<Instrument> getAllInstruments() {
        return instrumentRepository.findByDeletedFalse();
    }
    @Override
    public Instrument getInstrumentById(Long id) {
        return instrumentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Instrument not found with id: " + id
                ));
    }
    @Override
    public Instrument createInstrument(Instrument instrument) {

        if (instrumentRepository.findBySymbol(instrument.getSymbol()).isPresent()) {
            throw new IllegalArgumentException(
                    "Instrument already exists with symbol: " + instrument.getSymbol()
            );
        }

        return instrumentRepository.save(instrument);
    }
    @Override
    public Instrument updateInstrument(Long id, Instrument updatedInstrument) {
        Instrument existingInstrument = instrumentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instrument not found with id: " + id));

        existingInstrument.setSymbol(updatedInstrument.getSymbol());
        existingInstrument.setName(updatedInstrument.getName());
        existingInstrument.setExchange(updatedInstrument.getExchange());
        existingInstrument.setCurrentPrice(updatedInstrument.getCurrentPrice());
        existingInstrument.setPreviousClose(updatedInstrument.getPreviousClose());
        existingInstrument.setDayOpen(updatedInstrument.getDayOpen());

        return instrumentRepository.save(existingInstrument);
    }

    @Override
    public void deleteInstrument(Long id) {
        Instrument instrument = instrumentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instrument not found with id: " + id));

        instrument.setDeleted(true);
        instrumentRepository.save(instrument);
    }
}