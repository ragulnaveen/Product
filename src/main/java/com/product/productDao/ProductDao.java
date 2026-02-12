package com.product.productDao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.product.productEntity.Product;
import com.product.productRepository.ProductRepository;

@Repository
public class ProductDao {
@Autowired
ProductRepository cc;
public String all(List<Product> a) {
	cc.saveAll(a);
	return "sava successfull";
}
public String all() {
	cc.deleteAll();
	return"delete all successfully";
}
public List<Product>getall() {
	List<Product> a=cc.findAll();
	return a;
}
}
