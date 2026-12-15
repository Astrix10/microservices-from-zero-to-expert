package io.astrix.catalog.api;

import io.astrix.catalog.product.*;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.Map;

/** Maps expected domain and validation failures to consistent HTTP responses. */
@RestControllerAdvice
public class ApiExceptionHandler {
    @ExceptionHandler(ProductNotFoundException.class) ResponseEntity<Map<String,Object>> notFound(ProductNotFoundException e){return body(HttpStatus.NOT_FOUND,e.getMessage());}
    @ExceptionHandler(DuplicateSkuException.class) ResponseEntity<Map<String,Object>> conflict(DuplicateSkuException e){return body(HttpStatus.CONFLICT,e.getMessage());}
    @ExceptionHandler(MethodArgumentNotValidException.class) ResponseEntity<Map<String,Object>> invalid(MethodArgumentNotValidException e){
        String detail=e.getBindingResult().getFieldErrors().stream().map(x->x.getField()+": "+x.getDefaultMessage()).findFirst().orElse("Invalid request");
        return body(HttpStatus.BAD_REQUEST,detail);
    }
    private ResponseEntity<Map<String,Object>> body(HttpStatus s,String d){return ResponseEntity.status(s).body(Map.of("timestamp",Instant.now(),"status",s.value(),"error",s.getReasonPhrase(),"detail",d));}
}
