package com.furniture.product.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.furniture.product.entity.ProductEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Random;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductModel {

    @JsonProperty("productId")
    private long productId;

    @JsonProperty("productName")
    private String productName;

    @JsonProperty("productType")
    private String productType;

    @JsonProperty("productPrice")
    private String productPrice;

    @JsonProperty("quantity")
    private String quantity;

    @JsonProperty("storingDate")
    private LocalDate storingDate;

    @JsonProperty("modifyingDate")
    private Timestamp modifyingDate;

    public ProductEntity mapModelToEntity() {

        ProductEntity entity = new ProductEntity();
        Random random = new Random();
        long randomProductId = random.nextLong(1000000, 9000000);
        entity.setProductId(randomProductId);
        entity.setProductName(this.getProductName());
        entity.setProductType(this.getProductType());
        entity.setProductPrice(this.getProductPrice());
        entity.setQuantity(this.getQuantity());
        entity.setStoringDate(LocalDateTime.now().toLocalDate());
        entity.setModifyingDate(Timestamp.valueOf(LocalDateTime.now()));
        return entity;
    }


    public ProductModel mapEntityToModel(ProductEntity entity) {
        this.setProductId(entity.getProductId());
        this.setProductName(entity.getProductName());
        this.setProductType(entity.getProductType());
        this.setProductPrice(entity.getProductPrice());
        this.setQuantity(entity.getQuantity());
        this.setStoringDate(entity.getStoringDate());
        this.setModifyingDate(entity.getModifyingDate());
        return this;
    }
}
