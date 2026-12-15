package io.astrix.inventory;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Unit tests for stock reservation invariants. */
class StockItemTest{
    @Test void reservationDecrementsAvailableStock(){StockItem stock=new StockItem("SKU-1",8);stock.reserve(3);assertEquals(5,stock.getAvailableQuantity());}
    @Test void reservationCannotOverdrawStock(){StockItem stock=new StockItem("SKU-1",2);assertThrows(InsufficientStockException.class,()->stock.reserve(3));assertEquals(2,stock.getAvailableQuantity());}
    @Test void reservationMustBePositive(){StockItem stock=new StockItem("SKU-1",2);assertThrows(IllegalArgumentException.class,()->stock.reserve(0));}
}
