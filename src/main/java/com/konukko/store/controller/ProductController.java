package com.konukko.store.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.RequestParam;
import com.konukko.store.model.Product;

@RestController 
public class ProductController {
        @GetMapping("api/products/info")
        public Product productsInfo() {
            Product p= new Product(1,"cap",150);
            return p;
        }
        
}
