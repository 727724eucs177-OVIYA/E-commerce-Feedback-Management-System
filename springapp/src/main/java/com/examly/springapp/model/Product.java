package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;
    private String productName;
    private String description;
    private double price; 
    private Long stockQuantity;
   
    private Long categoryId;

    public Product()
    {

    }
    public Long getProductId()
    {
        return productId;
    }
    public void setProductId(Long productId)
    {
        this.productId=productId;
    }
    public String getProductName()
    {
        return productName;
    }
    public void setProductName(String productName)
    {
        this.productName=productName;
    }
    public String getDescription()
    {
        return description;
    }
    public void setDescription(String description)
    {
        this.description=description;
    }
    public double getPrice()
    {
        return price;
    }
    public void setPrice(double price)
    {
       this.price=price;
    }
    public Long getStockQuantity()
    {
        return stockQuantity;
    }
    public void setStockQuantity(Long stockQuantity)
    {
        this.stockQuantity=stockQuantity;
    }
    public Long getCategoryId()
    {
        return categoryId;
    }
    public void setCategoryId(Long categoryId)
    {
        this.categoryId=categoryId;
    }


}
