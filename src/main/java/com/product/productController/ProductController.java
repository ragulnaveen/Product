package com.product.productController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.product.productEntity.Product;
import com.product.productService.ProductService;

@RestController
public class ProductController {
@Autowired
ProductService aa;
@PostMapping (value="getall")
public String all(@RequestBody List<Product> a) {
	return aa.all(a);
}
@DeleteMapping (value="deleteall")
public String all() {
	return aa.all();
}
@GetMapping (value="getalll")
public List<Product> getall(){
	return aa.getall();
	
}
}
