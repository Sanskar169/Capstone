package com.product.productservice.controller;

import com.product.productservice.exceptions.ProductNotFoundException;
import com.product.productservice.models.Product;
import com.product.productservice.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private ProductService productService;

    @Autowired
    public ProductController (@Qualifier("dbProductService") ProductService productService){
        this.productService= productService;
    }

    @GetMapping("/")
    public List<Product> getAllProducts(){

        return productService.getAllProduct();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) throws ProductNotFoundException {

        /*try{
            return new ResponseEntity<>(
                    productService.getSingleProduct(id), HttpStatus.OK
            );
        }
        catch(ArithmeticException exception){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        //for the comparision for whitelabel dfirect error and 404 page not found,now below is the
        exceptipn hndler code
        */
        return new ResponseEntity<>(
                productService.getSingleProduct(id), HttpStatus.OK
        );

    }

    @PostMapping("/")
    public Product addNewProduct(@RequestBody Product product){
        return productService.addProduct(product);
    }


    @PutMapping("/{id}")
    public Product replaceProduct(@PathVariable Long id, @RequestBody Product product){

        return productService.replaceProduct(id, product);
    }
    @PatchMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {
        // Update partial fields (if supported)
        return productService.updatePartialProduct(id, product);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}
