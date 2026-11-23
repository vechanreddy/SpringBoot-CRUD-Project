package com.konukko.store.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController 
public class ProductController {
    @GetMapping("/api")
    public String productsInfo() {
        return "hello, products are available";
    }
    
    
}
