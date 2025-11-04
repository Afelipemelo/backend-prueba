package com.andresmelo.products_service.entity;

import com.andresmelo.products_service.model.ProductCategory;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="products")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name = "id")
    private Long  productId;

    @Column(name = "name", nullable=false, length=100)
    private String productName;

    @Column(name = "description")
    private String productDescription;

    @Column(name = "price", nullable=false, columnDefinition = "NUMERIC(10,2)")
    private Double productPrice;

    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false, length = 50)
    private ProductCategory productCategory;

    @Column(name = "images")
    private String productImages;
}
