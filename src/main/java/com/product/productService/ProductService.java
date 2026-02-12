package com.product.productService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.product.productDao.ProductDao;
import com.product.productEntity.Product;

@Service
public class ProductService {
@Autowired
ProductDao bb;
public String all(List <Product> a) {
	return bb.all(a);
}
public String all() {
	return bb.all();
}
public List<Product>getall() {
	return bb.getall();
}
}
