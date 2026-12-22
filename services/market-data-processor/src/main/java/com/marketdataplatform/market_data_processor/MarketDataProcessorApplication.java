package com.marketplatform.marketdataprocessor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class MarketDataProcessorApplication {

    public static void main(String[] args) {
        SpringApplication.run(
            MarketDataProcessorApplication.class, args
        );
    }
}