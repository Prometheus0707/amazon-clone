package com.fullclone.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.fullclone.service.ProductService;
import com.fullclone.model.Product;

@RestController
@RequestMapping("/api/products")
public class ProductController{

private final ProductService service;

public ProductController(ProductService service){
this.service = service;
}

@GetMapping
public List<Product> getAll(){
return service.getProducts();
}

@PostMapping
public Product add(@RequestBody Product p){
return service.save(p);
}
}