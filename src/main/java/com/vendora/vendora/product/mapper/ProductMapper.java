package com.vendora.vendora.product.mapper;

import com.vendora.vendora.product.Product;
import com.vendora.vendora.product.ProductVariant;
import com.vendora.vendora.product.dto.ProductRequestDto;
import com.vendora.vendora.product.dto.ProductResponseDto;
import com.vendora.vendora.product.dto.ProductVarientDto;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ProductMapper {

    private final ModelMapper modelMapper;

    public ProductVarientDto toVarientDto(ProductVariant productVarient){
        return modelMapper.map(productVarient, ProductVarientDto.class);
    }

    public ProductResponseDto toResponseDto(Product product){
        ProductResponseDto dto =  modelMapper.map(product, ProductResponseDto.class);
        dto.setSellerName(product.getSellerName());
//        dto.setCategoryName(product.getCategory().getName());
//        dto.setCategoryId(product.getCategory().getId());
        dto.setVariants(product.getVariants().stream().map(this::toVarientDto).collect(Collectors.toList()));
        return dto;
    }

    public Product toProductEntity(ProductRequestDto productRequestDto){
        Product product =  modelMapper.map(productRequestDto, Product.class);
//        dto.setSellerName(product.getSellerName());
//        dto.setCategoryName(product.getCategory().getName());
//        product.setCategory(product.getCategory().getId());
        List<ProductVariant> variants = product.getVariants().stream()
                .map(v->modelMapper.map(v, ProductVariant.class))
                .toList();
        variants.forEach(product::addVariant);
        return product;
    }
}
