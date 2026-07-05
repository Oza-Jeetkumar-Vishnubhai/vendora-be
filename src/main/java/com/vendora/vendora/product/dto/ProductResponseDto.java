package com.vendora.vendora.product.dto;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponseDto {
    private Long id;
    private Long sellerId;
    private String sellerName;
    private Long categoryId;
    private String categoryName;

    private String name;
    private String fullDescription;
    private List<String> tags;
    private List<String> images;
    private String vegNonVeg;
    private Integer maxOrderQuantityPerCustomer;

    private List<ProductVarientDto> variants;

    private Boolean active;
    private LocalDateTime createdAt;
}
