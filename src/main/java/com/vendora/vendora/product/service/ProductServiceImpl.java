package com.vendora.vendora.product.service;

import com.vendora.vendora.product.Product;
import com.vendora.vendora.product.dto.ProductRequestDto;
import com.vendora.vendora.product.dto.ProductResponseDto;
import com.vendora.vendora.product.mapper.ProductMapper;
import com.vendora.vendora.product.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;


    @Override
    public ProductResponseDto getProductById(Long id) throws Exception {
        //keep optional for now
        Product product = productRepository.findById(id)
                .orElseThrow(()->new Exception("Resource not found"));
        return productMapper.toResponseDto(product);
    }

    @Override
    public ProductResponseDto getProductByCategoryId(Long categoryId) {

        return null;
    }

    @Transactional
    @Override
    public ProductResponseDto createProduct(ProductRequestDto productRequestDto) {
        Product product = productMapper.toProductEntity(productRequestDto);
        Product saved = productRepository.save(product);
        return productMapper.toResponseDto(saved);
    }
}
