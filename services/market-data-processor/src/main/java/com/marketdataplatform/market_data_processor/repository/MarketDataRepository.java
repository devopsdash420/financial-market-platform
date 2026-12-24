package com.marketplatform.marketdataprocessor.repository;

import com.marketplatform.marketdataprocessor.model.MarketDataEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MarketDataRepository
        extends JpaRepository<MarketDataEntity, Long> {

    List<MarketDataEntity> findBySymbol(String symbol);

    List<MarketDataEntity> findTop10ByOrderByIdDesc();
}