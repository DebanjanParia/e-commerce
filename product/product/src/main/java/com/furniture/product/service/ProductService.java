package com.furniture.product.service;

import com.furniture.product.model.ProductModel;
import org.springframework.stereotype.Service;

@Service
public interface ProductService {


    ProductModel addProductDetails(ProductModel model);
}
