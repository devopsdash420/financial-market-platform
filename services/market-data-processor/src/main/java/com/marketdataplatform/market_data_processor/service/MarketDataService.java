package com.marketplatform.marketdataprocessor.service;

import com.marketplatform.marketdataprocessor.model.MarketEvent;
import org.springframework.stereotype.Service;

@Service
public class MarketDataService {

    public void processMarketEvent(MarketEvent event) {

        // Basic validation
        if (event.getSymbol() == null || event.getSymbol().isBlank()) {
            System.out.println("Invalid market event: Missing stock symbol");
            return;
        }

        if (event.getPrice() <= 0) {
            System.out.println("Invalid market event: Invalid price");
            return;
        }

        // Process valid event
        System.out.println("========== PROCESSED MARKET EVENT ==========");
        System.out.println("Stock Symbol : " + event.getSymbol());
        System.out.println("Price        : " + event.getPrice());
        System.out.println("Volume       : " + event.getVolume());
        System.out.println("Timestamp    : " + event.getTimestamp());
        System.out.println("=============================================");
    }
}