package com.vendora.vendora.product.service;

import com.vendora.vendora.product.dto.ProductRequestDto;
import com.vendora.vendora.product.dto.ProductResponseDto;

public interface ProductService {
    ProductResponseDto getProductById(Long id) throws Exception;
    ProductResponseDto getProductByCategoryId(Long categoryId);
    ProductResponseDto createProduct(ProductRequestDto productRequestDto);

}
