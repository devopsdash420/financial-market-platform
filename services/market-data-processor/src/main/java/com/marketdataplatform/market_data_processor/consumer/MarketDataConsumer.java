package com.marketplatform.marketdataprocessor.consumer;

import tools.jackson.databind.ObjectMapper;
import com.marketplatform.marketdataprocessor.model.MarketEvent;
import com.marketplatform.marketdataprocessor.service.MarketDataService;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class MarketDataConsumer {

    private final ObjectMapper objectMapper;
    private final MarketDataService marketDataService;

    public MarketDataConsumer(
            ObjectMapper objectMapper,
            MarketDataService marketDataService) {

        this.objectMapper = objectMapper;
        this.marketDataService = marketDataService;
    }

    @KafkaListener(
        topics = "market-data",
        groupId = "market-data-processors"
    )
    public void consume(String message) {

        try {
            MarketEvent event = objectMapper.readValue(
                message,
                MarketEvent.class
            );

            marketDataService.processMarketEvent(event);

        } catch (Exception e) {
            System.err.println(
                "Error processing market event: " + e.getMessage()
            );
        }
    }
}