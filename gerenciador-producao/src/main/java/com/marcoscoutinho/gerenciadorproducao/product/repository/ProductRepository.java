package com.marcoscoutinho.gerenciadorproducao.product.repository;

import com.marcoscoutinho.gerenciadorproducao.product.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

     boolean existsByCode(String code);
}
