package com.product.productservice.services;

import com.product.productservice.exceptions.ProductNotFoundException;
import com.product.productservice.models.Product;

import java.util.List;

public interface ProductService {

    Product getSingleProduct(Long id) throws ProductNotFoundException;

    List<Product> getAllProduct();

    Product replaceProduct(Long id, Product product);

    Product updatePartialProduct(Long id, Product product);

    Product addProduct(Product product);
    void deleteProduct(Long id);
}
