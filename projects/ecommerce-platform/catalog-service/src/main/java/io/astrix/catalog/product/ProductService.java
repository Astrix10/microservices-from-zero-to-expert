package io.astrix.catalog.product;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/** Coordinates catalogue use cases inside the service transaction boundary. */
@Service
@Transactional(readOnly=true)
public class ProductService {
    private final ProductRepository repository;
    public ProductService(ProductRepository repository) { this.repository=repository; }
    /** Returns all catalogue products. */
    public List<ProductResponse> findAll() { return repository.findAll().stream().map(ProductResponse::from).toList(); }
    /** Finds a product by its stock-keeping unit. */
    public ProductResponse findBySku(String sku) { return repository.findBySku(sku).map(ProductResponse::from).orElseThrow(() -> new ProductNotFoundException(-1L)); }
    /** Returns one product or throws when the identifier is unknown. */
    public ProductResponse findById(Long id) { return repository.findById(id).map(ProductResponse::from).orElseThrow(() -> new ProductNotFoundException(id)); }
    /** Creates a product while enforcing the SKU uniqueness rule. */
    @Transactional
    public ProductResponse create(ProductRequest request) {
        if(repository.existsBySku(request.sku())) throw new DuplicateSkuException(request.sku());
        return ProductResponse.from(repository.save(new Product(request.sku(),request.name(),request.description(),request.price())));
    }
}
