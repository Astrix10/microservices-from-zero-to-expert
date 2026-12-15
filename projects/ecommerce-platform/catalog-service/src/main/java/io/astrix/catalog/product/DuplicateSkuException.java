package io.astrix.catalog.product;
/** Indicates that a SKU is already assigned to a product. */
public class DuplicateSkuException extends RuntimeException { public DuplicateSkuException(String sku){super("SKU already exists: "+sku);} }
