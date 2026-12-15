package io.astrix.inventory;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;
import java.util.List;

/** HTTP adapter for stock initialization, lookup and reservation. */
@RestController @RequestMapping("/api/inventory")
public class InventoryController {
    private final StockRepository repository;
    public InventoryController(StockRepository repository){this.repository=repository;}
    public record StockRequest(@NotBlank @Size(max=64) String sku,@Min(0) int quantity){}
    public record ReservationRequest(@NotBlank @Size(max=64) String sku,@Min(1) int quantity){}
    public record StockResponse(Long id,String sku,int availableQuantity,long version,Instant updatedAt){static StockResponse from(StockItem s){return new StockResponse(s.getId(),s.getSku(),s.getAvailableQuantity(),s.getVersion(),s.getUpdatedAt());}}
    @GetMapping public List<StockResponse> findAll(){return repository.findAll().stream().map(StockResponse::from).toList();}
    @GetMapping("/{sku}") public StockResponse findBySku(@PathVariable String sku){return repository.findBySku(sku).map(StockResponse::from).orElseThrow(()->new StockNotFoundException(sku));}
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public StockResponse create(@Valid @RequestBody StockRequest request){if(repository.existsBySku(request.sku()))throw new DuplicateStockSkuException(request.sku());return StockResponse.from(repository.save(new StockItem(request.sku(),request.quantity())));}
    /** Atomically decrements available stock within the inventory database transaction. */
    @PostMapping("/reservations") @Transactional public StockResponse reserve(@Valid @RequestBody ReservationRequest request){StockItem stock=repository.findBySku(request.sku()).orElseThrow(()->new StockNotFoundException(request.sku()));stock.reserve(request.quantity());return StockResponse.from(repository.save(stock));}
}
