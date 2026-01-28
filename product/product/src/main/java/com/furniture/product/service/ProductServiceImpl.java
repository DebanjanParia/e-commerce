package com.furniture.product.service;

import com.furniture.product.entity.ProductEntity;
import com.furniture.product.model.ProductModel;
import com.furniture.product.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImpl implements ProductService{

    @Autowired
    private ProductRepository productRepository;

    @Override
    public ProductModel addProductDetails(ProductModel model) {

        ProductEntity entity = model.mapModelToEntity();
        productRepository.save(entity);
        return model.mapEntityToModel(entity);
    }
}
