package com.TradeX.tradex.config;
import java.math.BigDecimal;
import java.util.List;
import com.TradeX.tradex.model.Instrument;
import com.TradeX.tradex.repository.InstrumentRepository;
import org.springframework.stereotype.Component;
import org.springframework.boot.CommandLineRunner;

@Component
public class InstrumentSeeder implements CommandLineRunner {

    private final InstrumentRepository instrumentRepository;

    public InstrumentSeeder(InstrumentRepository instrumentRepository) {
        this.instrumentRepository = instrumentRepository;
    }

    @Override
    public void run(String... args) {

        if (instrumentRepository.count() == 0) {

            System.out.println("Instruments table is empty. Preparing to seed stocks.");

            List<Instrument> instruments = List.of(
                    new Instrument("RELIANCE", "Reliance Industries", "NSE",
                            new BigDecimal("1450.50"), new BigDecimal("1445.00"), new BigDecimal("1448.00")),

                    new Instrument("TCS", "Tata Consultancy Services", "NSE",
                            new BigDecimal("3200.00"), new BigDecimal("3185.00"), new BigDecimal("3190.00")),

                    new Instrument("INFY", "Infosys", "NSE",
                            new BigDecimal("1550.75"), new BigDecimal("1540.00"), new BigDecimal("1545.00")),

                    new Instrument("HDFCBANK", "HDFC Bank", "NSE",
                            new BigDecimal("1650.00"), new BigDecimal("1640.00"), new BigDecimal("1645.00")),

                    new Instrument("ICICIBANK", "ICICI Bank", "NSE",
                            new BigDecimal("1200.00"), new BigDecimal("1190.00"), new BigDecimal("1195.00")),

                    new Instrument("SBIN", "State Bank of India", "NSE",
                            new BigDecimal("800.00"), new BigDecimal("795.00"), new BigDecimal("798.00")),

                    new Instrument("ITC", "ITC Limited", "NSE",
                            new BigDecimal("450.00"), new BigDecimal("448.00"), new BigDecimal("449.00")),

                    new Instrument("LT", "Larsen & Toubro", "NSE",
                            new BigDecimal("3500.00"), new BigDecimal("3480.00"), new BigDecimal("3490.00")),

                    new Instrument("AXISBANK", "Axis Bank", "NSE",
                            new BigDecimal("1100.00"), new BigDecimal("1090.00"), new BigDecimal("1095.00")),

                    new Instrument("KOTAKBANK", "Kotak Mahindra Bank", "NSE",
                            new BigDecimal("1800.00"), new BigDecimal("1790.00"), new BigDecimal("1795.00")),

                    new Instrument("BHARTIARTL", "Bharti Airtel", "NSE",
                            new BigDecimal("1600.00"), new BigDecimal("1585.00"), new BigDecimal("1590.00")),

                    new Instrument("HINDUNILVR", "Hindustan Unilever", "NSE",
                            new BigDecimal("2400.00"), new BigDecimal("2390.00"), new BigDecimal("2395.00")),

                    new Instrument("MARUTI", "Maruti Suzuki India", "NSE",
                            new BigDecimal("12000.00"), new BigDecimal("11900.00"), new BigDecimal("11950.00")),

                    new Instrument("SUNPHARMA", "Sun Pharmaceutical", "NSE",
                            new BigDecimal("1700.00"), new BigDecimal("1685.00"), new BigDecimal("1690.00")),

                    new Instrument("WIPRO", "Wipro Limited", "NSE",
                            new BigDecimal("500.00"), new BigDecimal("495.00"), new BigDecimal("498.00"))
            );
            instrumentRepository.saveAll(instruments);

            System.out.println(instruments.size() + " stocks successfully saved to the database.");

        } else {

            System.out.println("Instruments already exist. Skipping seeding.");

        }
    }
}