package io.astrix.catalog.product;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/** HTTP adapter for the catalogue product resource. */
@RestController
@RequestMapping("/api/catalog/products")
public class ProductController {
    private final ProductService service;
    public ProductController(ProductService service){this.service=service;}
    @GetMapping public List<ProductResponse> findAll(){return service.findAll();}
    @GetMapping("/sku/{sku}") public ProductResponse findBySku(@PathVariable String sku){return service.findBySku(sku);}
    @GetMapping("/{id}") public ProductResponse findById(@PathVariable Long id){return service.findById(id);}
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse create(@Valid @RequestBody ProductRequest request){return service.create(request);}
}
