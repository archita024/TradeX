
package com.TradeX.tradex.repository;

import com.TradeX.tradex.model.Instrument;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface InstrumentRepository extends JpaRepository<Instrument, Long> {

    List<Instrument> findByDeletedFalse();

    Optional<Instrument> findBySymbol(String symbol);
}
