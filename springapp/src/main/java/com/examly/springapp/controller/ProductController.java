package com.examly.springapp.controller;

import java.net.http.HttpClient;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Category;
import com.examly.springapp.model.Product;
import com.examly.springapp.service.ProductService;


@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private ProductService service;

    @PostMapping 
    public ResponseEntity<Product>addProduct(@RequestBody Product product)
    {
        Product saved=service.addProduct(product);
        return new ResponseEntity<>(saved,HttpStatus.CREATED);
    } 
    @GetMapping
    public ResponseEntity<List<Product>>getAllProducts()
    {
        List<Product>products=service.getAllProducts();
        return new ResponseEntity<>(products,HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Product>getProductById(@PathVariable Long id)
    {
        return new ResponseEntity<>(service.getProductById(id),HttpStatus.OK);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Product>updateProduct(
        @PathVariable Long id,@RequestBody Product product)
    {
       return new ResponseEntity<>(service.updateProduct(id, product),HttpStatus.OK);
    }
    @GetMapping("/category/{name}")
    public ResponseEntity<List<Product>>getProductsByCategoryName(
        @PathVariable String name)
        {
            return new ResponseEntity<>(service.getProductsByCategoryName(name),HttpStatus.OK);
        }
    @GetMapping("/name/{name}")
    public ResponseEntity<?>getProductsByName(@PathVariable String name)
    {
        List<Product>products=service.getProductsByName(name);
        if(products.isEmpty())
        {
            return new ResponseEntity<>("No products found with name: "+name,HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(products,HttpStatus.OK);
    }

}