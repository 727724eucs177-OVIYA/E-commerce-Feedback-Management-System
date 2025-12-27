package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.examly.springapp.model.Category;
import com.examly.springapp.repository.CategoryRepo;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepo repo;

    public Category addCategory(Category category)
    {
        return repo.save(category);
    }

    public List<Category>getAllcategories()
    {
        return repo.findAll();
    }

    public Category getCategoryById(Long categoryId)
    {
        return repo.findById(categoryId).orElse(null);

    }
    public Category updateCategory(Long categoryId,Category category)
    {
        if(!repo.existsById(categoryId))
        {
            return null;
        }
        category.setCategory(categoryId);
        return repo.save(category);
    }
    public boolean deleteCategory(Long categoryId)
    {
        if(!repo.existsById(categoryId))
        {
            return false;
        }
        repo.deleteById(categoryId);
        return true;
    }
    public Page<Category>getCategoriesWithPagination(int page,int size)
    {
        return repo.findAll(PageRequest.of(page,size));
    }

}






    