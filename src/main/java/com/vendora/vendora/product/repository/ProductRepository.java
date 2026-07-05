package com.vendora.vendora.product.repository;

import com.vendora.vendora.product.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;

import java.awt.print.Pageable;

public interface ProductRepository extends JpaRepository<Product,Long> {
//    Page<Product> findBySellerIdAndActiveTrue(Long sellerId, Pageable pageable);
//    Page<Product> findByCategoryIdAndActiveTrue(Long categoryId, Pageable pageable);
}
