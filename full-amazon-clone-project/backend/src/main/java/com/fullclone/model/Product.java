package com.fullclone.model;
import jakarta.persistence.*;

@Entity
public class Product {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private String name;
private String description;
private double price;
private int stock;
private String imageUrl;
private String category;

public Long getId(){return id;}
public String getName(){return name;}
public void setName(String name){this.name=name;}
public double getPrice(){return price;}
public void setPrice(double price){this.price=price;}
}