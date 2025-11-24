package com.example.ecommerce_jpa.Services;

import com.example.ecommerce_jpa.Models.Category;
import com.example.ecommerce_jpa.Repositories.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public List<Category> getAllCategories(){
        return categoryRepository.findAll();
    }

    public void addCategory(Category category){
        categoryRepository.save(category);
    }

    public boolean updateCategory(Integer id, Category category){
        Category oldCategory = categoryRepository.getById(id);
        if(oldCategory==null){
            return false;
        }
        oldCategory.setName(category.getName());
        categoryRepository.save(oldCategory);
        return true;
    }

    public boolean deleteCategory(Integer id){
        Category oldCategory = categoryRepository.getById(id);
        if(oldCategory==null){
            return false;
        }
        categoryRepository.delete(oldCategory);
        return true;
    }
}
