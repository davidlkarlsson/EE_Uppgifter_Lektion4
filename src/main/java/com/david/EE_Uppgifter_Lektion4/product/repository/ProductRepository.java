package com.david.EE_Uppgifter_Lektion4.product.repository;

import com.david.EE_Uppgifter_Lektion4.product.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findByName(String name);
}
