package com.product.productservice.services;

import com.product.productservice.dto.FakeStoreProductDto;
import com.product.productservice.exceptions.ProductNotFoundException;
import com.product.productservice.models.Category;
import com.product.productservice.models.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMessage;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.client.HttpMessageConverterExtractor;
import org.springframework.web.client.RequestCallback;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
public class FakeStoreProductService implements ProductService{

    private RestTemplate restTemplate;

    @Autowired
    public FakeStoreProductService(RestTemplate restTemplate){
        this.restTemplate = restTemplate;
    }
    private Product convertFakeStoreProductToProduct(FakeStoreProductDto fakeStoreProductDto){
        Product p = new Product();
        p.setTitle(fakeStoreProductDto.getTitle());
        p.setId(fakeStoreProductDto.getId());
        p.setPrice(fakeStoreProductDto.getPrice());
        p.setDescription(fakeStoreProductDto.getDescription());
        p.setImageUrl(fakeStoreProductDto.getImage());
        p.setCategory(new Category());
        p.getCategory().setName(fakeStoreProductDto.getCategory());
        return p;
    }
    @Override
    public Product getSingleProduct(Long id) throws ProductNotFoundException {
//        int a = 1 / 0; for execption handling
        FakeStoreProductDto productDto = restTemplate.getForObject(
                "https://fakestoreapi.com/products/"+id , FakeStoreProductDto.class
        );

        if(productDto == null){
            //if prodycct is not found
            throw new ProductNotFoundException("Product with "+id+" not found");
        }
        return convertFakeStoreProductToProduct(productDto);
    }

    @Override
    public List<Product> getAllProduct() {
        FakeStoreProductDto[] responses = restTemplate.getForObject("https://fakestoreapi.com/products" ,FakeStoreProductDto[].class
        );
        List<Product> answers = new ArrayList<>();
        for(FakeStoreProductDto dto: responses){
            answers.add(convertFakeStoreProductToProduct(dto));
        }
        return answers;
    }

    public Product replaceProduct(Long id, Product product){
        //here we have convert the Produt to fakeStoreProduct in order to get the corret response due to the differenes in Category

        RequestCallback  requestCallback =restTemplate.httpEntityCallback(new FakeStoreProductDto(), FakeStoreProductDto.class);
        HttpMessageConverterExtractor<FakeStoreProductDto> requestExtractor = new HttpMessageConverterExtractor<>(FakeStoreProductDto.class, restTemplate.getMessageConverters());
        FakeStoreProductDto  response = restTemplate.execute("https://fakestoreapi.com/products/" + id, HttpMethod.PUT, requestCallback, requestExtractor);
        return convertFakeStoreProductToProduct(response);
    }

    @Override
    public Product updatePartialProduct(Long id, Product product) {
        FakeStoreProductDto dto = new FakeStoreProductDto();
        dto.setTitle(product.getTitle());
        dto.setPrice(product.getPrice());
        dto.setDescription(product.getDescription());
        dto.setImage(product.getImageUrl());
        dto.setCategory(product.getCategory().getName());

        RequestCallback requestCallback = restTemplate.httpEntityCallback(dto, FakeStoreProductDto.class);
        HttpMessageConverterExtractor<FakeStoreProductDto> requestExtractor =
                new HttpMessageConverterExtractor<>(FakeStoreProductDto.class, restTemplate.getMessageConverters());
        FakeStoreProductDto response = restTemplate.execute(
                "https://fakestoreapi.com/products/" + id, HttpMethod.PATCH, requestCallback, requestExtractor
        );
        return convertFakeStoreProductToProduct(response);
    }

    public Product addProduct(@RequestBody Product product){
        // Convert Product to DTO expected by FakeStore
        FakeStoreProductDto dto = new FakeStoreProductDto();
        dto.setTitle(product.getTitle());
        dto.setPrice(product.getPrice());
        dto.setDescription(product.getDescription());
        dto.setImage(product.getImageUrl());
        dto.setCategory(product.getCategory().getName());

        FakeStoreProductDto response = restTemplate.postForObject(
                "https://fakestoreapi.com/products",
                dto,
                FakeStoreProductDto.class
        );
        return convertFakeStoreProductToProduct(response);
    }

    @Override
    public void deleteProduct(Long id) {
        restTemplate.delete("https://fakestoreapi.com/products/" + id);
    }

}
