package io.astrix.inventory;

/** Indicates that stock for a requested SKU does not exist. */
class StockNotFoundException extends RuntimeException{StockNotFoundException(String sku){super("Stock record not found for SKU: "+sku);}}
/** Indicates that an inventory SKU is already initialized. */
class DuplicateStockSkuException extends RuntimeException{DuplicateStockSkuException(String sku){super("Stock already initialized for SKU: "+sku);}}
/** Indicates that a reservation exceeds currently available quantity. */
class InsufficientStockException extends RuntimeException{InsufficientStockException(String sku,int available,int requested){super("Insufficient stock for %s: available=%d, requested=%d".formatted(sku,available,requested));}}
