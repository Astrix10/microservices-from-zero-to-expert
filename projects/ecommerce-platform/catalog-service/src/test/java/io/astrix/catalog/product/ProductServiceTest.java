package io.astrix.catalog.product;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/** Unit tests for catalogue business rules without database infrastructure. */
@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
    @Mock ProductRepository repository;
    @InjectMocks ProductService service;
    @Test void createsProductWhenSkuIsAvailable(){
        var request=new ProductRequest("SKU-1","Keyboard","Mechanical",new BigDecimal("79.90"));
        when(repository.existsBySku("SKU-1")).thenReturn(false);
        when(repository.save(any(Product.class))).thenAnswer(inv->inv.getArgument(0));
        var response=service.create(request);
        assertEquals("SKU-1",response.sku()); assertEquals(new BigDecimal("79.90"),response.price());
        verify(repository).save(any(Product.class));
    }
    @Test void rejectsDuplicateSku(){
        when(repository.existsBySku("SKU-1")).thenReturn(true);
        var request=new ProductRequest("SKU-1","Keyboard",null,new BigDecimal("79.90"));
        assertThrows(DuplicateSkuException.class,()->service.create(request)); verify(repository,never()).save(any());
    }
    @Test void reportsMissingProduct(){when(repository.findById(42L)).thenReturn(Optional.empty());assertThrows(ProductNotFoundException.class,()->service.findById(42L));}
}
