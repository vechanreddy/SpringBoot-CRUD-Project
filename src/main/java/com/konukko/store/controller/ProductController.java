package com.konukko.store.controller;

import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;

import com.konukko.store.entity.Product;
import com.konukko.store.service.ProductService;

@RestController 
public class ProductController {

        @Autowired 
        private final ProductService productservice;

        public ProductController(ProductService productservice){
            this.productservice=productservice;
        }



        @GetMapping("api/products/info")
        public List<Product> getProductsInfo() {
            return productservice.getProductsInfo();
        }
        
}