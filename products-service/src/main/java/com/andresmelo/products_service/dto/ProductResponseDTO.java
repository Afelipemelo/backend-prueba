package com.andresmelo.products_service.dto;

import com.andresmelo.products_service.model.ProductCategory;
import lombok.Data;

import java.util.List;

@Data
public class ProductResponseDTO {
    private Long productId;
    private String productName;
    private String productDescription;
    private Double productPrice;
    private ProductCategory productCategory;
    private List<String> productImages;
}
