package com.furniture.product.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "product_details")
@NoArgsConstructor
@AllArgsConstructor
public class ProductEntity {

    @Id
    @Column(name = "product_id")
    private long productId;

    @Column(name = "product_name")
    private String productName;

    @Column(name = "product_type")
    private String productType;

    @Column(name = "product_price")
    private String productPrice;

    @Column(name = "quantity")
    private String quantity;

    @Column(name = "is_available")
    private boolean isAvailable;

    @Column(name = "storing_date")
    private LocalDate storingDate;

    @Column(name = "modifying_date")
    private Timestamp modifyingDate;
}
