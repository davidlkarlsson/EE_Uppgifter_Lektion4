package com.david.EE_Uppgifter_Lektion4.product.controller;

import com.david.EE_Uppgifter_Lektion4.product.entity.Product;
import com.david.EE_Uppgifter_Lektion4.product.dto.CreateProductDTO;
import com.david.EE_Uppgifter_Lektion4.product.service.ProductService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/product")
public class ProductController {

    private final ProductService productService;
    private final Logger log = LoggerFactory.getLogger(this.getClass());


    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/create")
    public ResponseEntity<Product> createProduct(@Valid @RequestBody CreateProductDTO productDTO) {

        log.info("Request received to create product on :8080/api/v1/product/create: {}", productDTO);

        Product created = productService.createProduct(productDTO);

        log.info("Product created: {}", created);

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/findproduct")
    public ResponseEntity<Product> findProduct(@RequestParam String name) {

        log.info("Searching for product by name: {}", name);

        Product found = productService.findByName(name);

        log.info("Product found: {}", found);

        return ResponseEntity.status(HttpStatus.OK).body(found);
    }
}
