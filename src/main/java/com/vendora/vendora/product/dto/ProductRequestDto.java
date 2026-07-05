package com.vendora.vendora.product.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class ProductRequestDto {
    @NotBlank(message = "Product name is required")
    private String name;

//    @NotNull(message = "Category is required")
//    private Long categoryId;

    private String shortDescription;

    private String fullDescription;

    private List<String> tags;

    private List<String> images;

    private String vegNonVeg; // "VEG", "NON_VEG", "NOT_APPLICABLE"

    private Boolean madeToOrder;

    private Integer minOrderQuantity;

    private Integer maxOrderQuantityPerCustomer;

    @NotEmpty(message = "At least one variant is required")
    @Valid
    private List<ProductVarientDto> variants;
}
