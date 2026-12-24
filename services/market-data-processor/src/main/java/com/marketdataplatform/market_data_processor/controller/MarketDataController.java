package com.marketplatform.marketdataprocessor.controller;

import com.marketplatform.marketdataprocessor.model.MarketDataEntity;
import com.marketplatform.marketdataprocessor.repository.MarketDataRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/market-data")
public class MarketDataController {

    private final MarketDataRepository marketDataRepository;

    public MarketDataController(
            MarketDataRepository marketDataRepository) {
        this.marketDataRepository = marketDataRepository;
    }

    // Get all market data
    @GetMapping
    public List<MarketDataEntity> getAllMarketData() {
        return marketDataRepository.findAll();
    }

    // Get market data by stock symbol
    @GetMapping("/{symbol}")
    public List<MarketDataEntity> getMarketDataBySymbol(
            @PathVariable String symbol) {
        return marketDataRepository.findBySymbol(symbol);
    }

    // Get latest 10 market events
    @GetMapping("/latest")
    public List<MarketDataEntity> getLatestMarketData() {
        return marketDataRepository.findTop10ByOrderByIdDesc();
    }
}