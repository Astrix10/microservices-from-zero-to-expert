package io.astrix.catalog.product;
/** Indicates that a product identifier does not exist. */
public class ProductNotFoundException extends RuntimeException { public ProductNotFoundException(Long id){super("Product %d was not found".formatted(id));} }
