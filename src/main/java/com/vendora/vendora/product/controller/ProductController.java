package com.vendora.vendora.product.controller;

import com.vendora.vendora.product.dto.ProductRequestDto;
import com.vendora.vendora.product.dto.ProductResponseDto;
import com.vendora.vendora.product.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/")
    public String healthCheck(){
        return "hello";
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDto> getProductById(@PathVariable Long id) throws Exception {
        ProductResponseDto product = productService.getProductById(id);
        return ResponseEntity.ok(product);
    }

    @PostMapping("/create")
    public ResponseEntity<ProductResponseDto> createProduct(@Valid @RequestBody ProductRequestDto productRequestDto){
        ProductResponseDto created = productService.createProduct(productRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
}
