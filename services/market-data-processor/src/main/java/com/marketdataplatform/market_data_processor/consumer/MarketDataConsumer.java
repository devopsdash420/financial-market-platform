
package com.marketplatform.marketdataprocessor.consumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.marketplatform.marketdataprocessor.model.MarketEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class MarketDataConsumer {
    
    private final ObjectMapper objectMapper = new ObjectMapper();

    public MarketDataConsumer() {
        System.out.println("MarketDataConsumer bean created!");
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

            System.out.println("========== MARKET EVENT ==========");
            System.out.println("Stock Symbol : " + event.getSymbol());
            System.out.println("Price        : " + event.getPrice());
            System.out.println("Volume       : " + event.getVolume());
            System.out.println("Timestamp    : " + event.getTimestamp());
            System.out.println("==================================");

        } catch (Exception e) {
            System.err.println("Error processing market event: " + e.getMessage());
        }
    }
}
