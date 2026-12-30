package com.TradeX.tradex;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@EnableScheduling
@ConfigurationPropertiesScan
public class TradexApplication {

	public static void main(String[] args) {

		org.springframework.boot.SpringApplication.run(
				TradexApplication.class, args
		);
	}

}
