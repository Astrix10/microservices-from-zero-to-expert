package io.astrix.catalog.product;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/** Validated HTTP input for product creation. */
public record ProductRequest(@NotBlank @Size(max=64) String sku,
        @NotBlank @Size(max=160) String name, @Size(max=2000) String description,
        @NotNull @DecimalMin("0.01") @Digits(integer=10, fraction=2) BigDecimal price) { }
