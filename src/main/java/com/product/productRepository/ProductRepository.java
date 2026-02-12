package com.product.productRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.product.productEntity.Product;

public interface ProductRepository extends JpaRepository <Product,Integer> {

}
