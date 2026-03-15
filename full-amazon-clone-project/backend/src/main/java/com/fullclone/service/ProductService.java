package com.fullclone.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.fullclone.model.Product;
import com.fullclone.repository.ProductRepository;

@Service
public class ProductService{

private final ProductRepository repo;

public ProductService(ProductRepository repo){
this.repo = repo;
}

public List<Product> getProducts(){
return repo.findAll();
}

public Product save(Product p){
return repo.save(p);
}
}