package com.furniture.product.controller;

import com.furniture.product.model.ProductModel;
import com.furniture.product.service.ProductService;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class ProductController {

    //@Autowired
    private ProductService productService;

    public ProductController(ProductService productService){
         this.productService = productService;
    }

    @PostMapping("/add")
    public ResponseEntity<ProductModel> addProduct(@RequestBody ProductModel model){
        return new ResponseEntity<>(productService.addProductDetails(model), HttpStatusCode.valueOf(201));
    }

}
