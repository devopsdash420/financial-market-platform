package com.marketplatform.marketdataprocessor.service;

import com.marketplatform.marketdataprocessor.model.MarketDataEntity;
import com.marketplatform.marketdataprocessor.model.MarketEvent;
import com.marketplatform.marketdataprocessor.repository.MarketDataRepository;

import org.springframework.stereotype.Service;
import java.time.OffsetDateTime;

@Service
public class MarketDataService {

    private final MarketDataRepository marketDataRepository;

    public MarketDataService(MarketDataRepository marketDataRepository) {
        this.marketDataRepository = marketDataRepository;
    }

    public void processMarketEvent(MarketEvent event) {

        if (event.getSymbol() == null || event.getSymbol().isBlank()) {
            System.out.println("Invalid event: Missing stock symbol");
            return;
        }

        if (event.getPrice() <= 0) {
            System.out.println("Invalid event: Invalid price");
            return;
        }

        MarketDataEntity entity = new MarketDataEntity();

        entity.setEventId(event.getEvent_id());
        entity.setSymbol(event.getSymbol());
        entity.setPrice(event.getPrice());
        entity.setVolume(event.getVolume());
        entity.setEventTimestamp(
            OffsetDateTime.parse(event.getTimestamp())
        );

        marketDataRepository.save(entity);

        System.out.println(
            "Market event saved successfully: " + event.getSymbol()
        );
    }
}