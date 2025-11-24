package com.example.ecommerce_jpa.Services;

import com.example.ecommerce_jpa.Models.Category;
import com.example.ecommerce_jpa.Models.Product;
import com.example.ecommerce_jpa.Repositories.CategoryRepository;
import com.example.ecommerce_jpa.Repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;


    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    public boolean addProduct(Product product){
        for(Category c:categoryRepository.findAll()){
            if(c.getId().equals(product.getCategoryID())){
              productRepository.save(product);
              return true;
            }
        }
        return false;
    }

    public boolean updateProduct(Integer id,Product product){
        Product oldProduct = productRepository.getById(id);
        if(oldProduct==null){
            return false;
        }
        oldProduct.setName(product.getName());
        oldProduct.setPrice(product.getPrice());
        oldProduct.setCategoryID(product.getCategoryID());
        productRepository.save(oldProduct);
        return true;
    }

    public boolean deleteProduct(Integer id){
        Product oldProduct = productRepository.getById(id);
        if(oldProduct==null){
            return false;
        }
        productRepository.delete(oldProduct);
        return true;
    }


}
