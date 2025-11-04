package com.andresmelo.inventory_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "inventories")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;

    @Column(name = "product_id", nullable = false)
    private Long  productId;

    @Column(name = "stock", nullable = false)
    private Integer stock;

    @Column(name = "update")
    private LocalDateTime lastUpdate;

}
