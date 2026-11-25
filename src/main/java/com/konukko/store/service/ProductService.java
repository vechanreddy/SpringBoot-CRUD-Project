package com.konukko.store.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.konukko.store.model.Product;

@Service 
public class ProductService {
    public List<Product> getProductsInfo(){
        List<Product> products= new ArrayList<>();
        products.add(new Product(1, "cap", 900));
        products.add(new Product(2, "shades",500));
        return products;
    }
}
