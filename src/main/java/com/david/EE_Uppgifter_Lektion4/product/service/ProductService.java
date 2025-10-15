package com.david.EE_Uppgifter_Lektion4.product.service;

import com.david.EE_Uppgifter_Lektion4.product.entity.Product;
import com.david.EE_Uppgifter_Lektion4.product.exception.ProductNotFoundException;
import com.david.EE_Uppgifter_Lektion4.product.repository.ProductRepository;
import com.david.EE_Uppgifter_Lektion4.product.dto.CreateProductDTO;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product createProduct(CreateProductDTO productDTO) {

        Product product = new Product();
        product.setName(productDTO.name());
        product.setPrice(productDTO.price());
        return productRepository.save(product);
    }

    public Product findByName(String name) {
        return productRepository.findByName(name)
                .orElseThrow (() -> new ProductNotFoundException(name));
    }
}
