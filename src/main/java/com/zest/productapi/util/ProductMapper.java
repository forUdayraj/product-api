package com.zest.productapi.util;

import com.zest.productapi.dto.ProductRequest;
import com.zest.productapi.dto.ProductResponse;
import com.zest.productapi.entity.Product;

import java.time.LocalDateTime;

public class ProductMapper {

    public static Product toEntity(ProductRequest request) {
        return Product.builder()
                .productName(request.getProductName())
                .createdBy(request.getCreatedBy())
                .createdOn(LocalDateTime.now())
                .modifiedBy(request.getModifiedBy())
                .build();
    }

    public static ProductResponse toResponse(Product product) {
        return ProductResponse.builder()
                .id(product.getId())
                .productName(product.getProductName())
                .createdBy(product.getCreatedBy())
                .createdOn(product.getCreatedOn())
                .modifiedBy(product.getModifiedBy())
                .modifiedOn(product.getModifiedOn())
                .build();
    }
}