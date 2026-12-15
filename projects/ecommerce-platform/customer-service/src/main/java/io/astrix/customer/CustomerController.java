package io.astrix.customer;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.List;

/** HTTP API for customer registration and lookup. */
@RestController @RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerRepository repository;
    public CustomerController(CustomerRepository repository){this.repository=repository;}
    public record CreateCustomerRequest(@NotBlank @Size(max=120) String fullName,@NotBlank @Email @Size(max=254) String email){}
    public record CustomerResponse(Long id,String fullName,String email,Instant createdAt){static CustomerResponse from(Customer c){return new CustomerResponse(c.getId(),c.getFullName(),c.getEmail(),c.getCreatedAt());}}
    @GetMapping public List<CustomerResponse> findAll(){return repository.findAll().stream().map(CustomerResponse::from).toList();}
    @GetMapping("/{id}") public CustomerResponse findById(@PathVariable Long id){return repository.findById(id).map(CustomerResponse::from).orElseThrow(()->new CustomerNotFoundException(id));}
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public CustomerResponse create(@Valid @RequestBody CreateCustomerRequest request){
        if(repository.existsByEmailIgnoreCase(request.email()))throw new DuplicateCustomerEmailException(request.email());
        return CustomerResponse.from(repository.save(new Customer(request.fullName(),request.email())));
    }
}
