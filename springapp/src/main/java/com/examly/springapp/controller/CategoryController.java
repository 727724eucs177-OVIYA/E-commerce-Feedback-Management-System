package com.examly.springapp.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Category;
import com.examly.springapp.service.CategoryService;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    @Autowired
    private CategoryService service;
    @PostMapping
    public ResponseEntity<Category>addCategory(@RequestBody Category category)
    {
        if(category == null || category.getCategoryName()==null || category.getCategoryName().trim().isEmpty())
        {
            return ResponseEntity.badRequest().build();

        }
        Category saved=service.addCategory(category);
        return new ResponseEntity<>(saved,HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<Category>>getAllcategories()
    {
        List<Category>list=service.getAllcategories();
        if (list== null || list.isEmpty())
        {
           return ResponseEntity.noContent().build();

        }
        return new ResponseEntity<>(list,HttpStatus.OK);
    } 
    @GetMapping("/{categoryId}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Long categoryId)
    {
           if(categoryId == null || categoryId <=0)
           {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
           }
            Category n=service.getCategoryById(categoryId);
            if( n== null)
            {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(n,HttpStatus.OK);
    }
    @PutMapping("/{categoryId}")
    public ResponseEntity<Category> updateCategory(@PathVariable Long categoryId,@RequestBody Category category)
    {
        if(categoryId ==null || categoryId <=0 || category == null || category.getCategoryName() == null || category.getCategoryName().trim().isEmpty())
        {
            return ResponseEntity.badRequest().build();
        }
        Category updated=service.updateCategory(categoryId,category);
        if(updated == null)
        {
            return ResponseEntity.noContent().build();

        }
        return new ResponseEntity<>(updated,HttpStatus.OK);
    }
    @DeleteMapping("/{categoryId}")
    public ResponseEntity<Void>deleteCategory(@PathVariable Long categoryId)
    {
      if(categoryId == null || categoryId <=0)
      {
        return ResponseEntity.badRequest().build();
      }
      boolean deleted=service.deleteCategory(categoryId);
      if(!deleted)
      {
        return ResponseEntity.noContent().build();

      }
      return new ResponseEntity<>(HttpStatus.OK);
    }
    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<Category>>getPaginatedCategories(
        @PathVariable int page,
        @PathVariable int size){
           
            Page<Category>result=service.getCategoriesWithPagination(page,size);
            return new ResponseEntity<>(result,HttpStatus.OK);
        }
    
}
    