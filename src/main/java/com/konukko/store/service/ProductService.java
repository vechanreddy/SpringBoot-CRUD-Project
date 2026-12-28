package com.konukko.store.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.konukko.store.entity.Product;

@Service 
public class ProductService {
    public List<Product> getProductsInfo(){
        List<Product> products= new ArrayList<>();
        products.add(new Product(1L, "cap", 900, "Cotton baseball cap", "Accessories"));
        products.add(new Product(2L, "shades", 500, "Classic sunglasses", "Accessories"));
        return products;
    }
}