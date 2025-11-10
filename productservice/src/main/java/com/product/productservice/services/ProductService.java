package com.product.productservice.services;

import com.product.productservice.models.Product;

import java.util.List;

public interface ProductService {

    Product getSingleProduct(Long id);

    List<Product> getAllProduct();

    Product replaceProduct(Long id, Product product);
}
