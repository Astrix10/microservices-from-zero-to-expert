package io.astrix.inventory;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/** Persistence port for inventory-owned stock records. */
public interface StockRepository extends JpaRepository<StockItem,Long>{Optional<StockItem> findBySku(String sku);boolean existsBySku(String sku);}
