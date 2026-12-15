package io.astrix.order;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

/** Coordinates the initial synchronous order submission workflow. */
@RestController @RequestMapping("/api/orders")
public class OrderController {
    private final OrderRepository orders;
    private final RestClient clients;
    public OrderController(OrderRepository orders,RestClient.Builder builder){this.orders=orders;this.clients=builder.build();}
    public record CreateOrderRequest(@NotNull @Positive Long customerId,@NotBlank @Size(max=64) String sku,@Min(1) @Max(1000) int quantity){}
    public record CustomerView(Long id,String fullName,String email,Instant createdAt){}
    public record ProductView(Long id,String sku,String name,String description,BigDecimal price,Instant createdAt){}
    public record StockView(Long id,String sku,int availableQuantity,long version,Instant updatedAt){}
    public record StockReservation(String sku,int quantity){}
    public record OrderResponse(Long id,Long customerId,String sku,int quantity,BigDecimal unitPrice,BigDecimal totalAmount,String status,Instant createdAt){static OrderResponse from(OrderRecord o){return new OrderResponse(o.getId(),o.getCustomerId(),o.getSku(),o.getQuantity(),o.getUnitPrice(),o.getTotalAmount(),o.getStatus(),o.getCreatedAt());}}
    @GetMapping public List<OrderResponse> findAll(){return orders.findAll().stream().map(OrderResponse::from).toList();}
    @GetMapping("/{id}") public OrderResponse findById(@PathVariable Long id){return orders.findById(id).map(OrderResponse::from).orElseThrow(()->new OrderNotFoundException(id));}
    /** Validates customer and product, reserves inventory, then persists the order. */
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse create(@Valid @RequestBody CreateOrderRequest request){
        clients.get().uri("http://customer-service/api/customers/{id}",request.customerId()).retrieve().body(CustomerView.class);
        ProductView product=clients.get().uri("http://catalog-service/api/catalog/products/sku/{sku}",request.sku()).retrieve().body(ProductView.class);
        if(product==null)throw new IllegalStateException("Catalogue returned an empty product response");
        clients.post().uri("http://inventory-service/api/inventory/reservations").body(new StockReservation(request.sku(),request.quantity())).retrieve().body(StockView.class);
        return OrderResponse.from(orders.save(new OrderRecord(request.customerId(),request.sku(),request.quantity(),product.price())));
    }
}
