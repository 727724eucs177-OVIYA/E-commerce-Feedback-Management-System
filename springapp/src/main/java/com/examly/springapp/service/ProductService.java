package com.examly.springapp.service;

import java.util.List;
import java.util.Locale.Category;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;

@Service
public class ProductService {
    @Autowired
    private ProductRepo repo;
    
    public Product addProduct(Product product)
    {
        return repo.save(product);
    }
    public List<Product>getAllProducts()
    {
        return repo.findAll();
    }
    public Product getProductById(Long id)
    {
        return repo.findById(id).orElse(null);
    }
    public Product updateProduct(Long id,Product product)
    {
        Product existing =repo.findById(id).orElse(null);
        if(existing != null)
        {
            existing.setProductName(product.getProductName());
            existing.setDescription(product.getDescription());
            existing.setPrice(product.getPrice());
            existing.setStockQuantity(product.getStockQuantity());
            existing.setCategoryId(product.getCategoryId());
            return repo.save(existing);
        }
        return null;
    }
    public List<Product>getProductsByCategoryName(String name)
    {
        return repo.findAll();
    }
    public List<Product>getProductsByName(String name)
    {
        return repo.findByProductName(name);
    }

}