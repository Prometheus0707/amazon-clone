package com.fullclone.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.fullclone.model.Product;

public interface ProductRepository extends JpaRepository<Product,Long> {}