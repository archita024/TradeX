package com.TradeX.tradex.service;

import com.TradeX.tradex.model.Instrument;
import java.util.List;

public interface InstrumentService {
    List<Instrument> getAllInstruments();
    Instrument getInstrumentById(Long id);
    Instrument createInstrument(Instrument instrument);
    Instrument updateInstrument(Long id, Instrument instrument);
    void deleteInstrument(Long id);
}