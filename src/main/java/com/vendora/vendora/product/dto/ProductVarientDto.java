package com.vendora.vendora.product.dto;

import com.vendora.vendora.product.Product;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductVarientDto {
    private Long id;
    @NotBlank(message = "Unit is required, e.g. 250g or 1 piece")
    private String unit;
    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")// e.g. "100g", "250g", "1kg", "1 piece"
    private BigDecimal price;
    private BigDecimal discountedPrice;
    @NotNull(message = "Stock quantity is required")
    @PositiveOrZero(message = "Stock quantity cannot be negative")
    private Integer stockQuantity;
    private Integer lowStockThreshold = 5;
    private Integer weightGrams;
    // Only populated in responses, ignored on request payloads
    private Boolean inStock;
}
