package com.example.ecommerce_jpa.Services;

import com.example.ecommerce_jpa.Models.Merchant;
import com.example.ecommerce_jpa.Models.MerchantStock;
import com.example.ecommerce_jpa.Models.Product;
import com.example.ecommerce_jpa.Repositories.MerchantRepository;
import com.example.ecommerce_jpa.Repositories.MerchantStockRepository;
import com.example.ecommerce_jpa.Repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MerchantStockService {
    private final MerchantStockRepository merchantStockRepository;
    private final MerchantRepository merchantRepository;
    private final ProductRepository productRepository;

    public List<MerchantStock> getAllMS(){
        return merchantStockRepository.findAll();
    }

    public String addMS(MerchantStock merchantStock){
        Merchant merchant = merchantRepository.getById(merchantStock.getMerchantID());
        if(merchant==null){
            return "merchant ID was not found";
        }
        Product product = productRepository.getById(merchantStock.getProductID());
        if(product==null){
            return "product ID was not found";
        }
        merchantStockRepository.save(merchantStock);
        return "merchant stock added successfully";
    }

    public String updateMS(Integer id ,MerchantStock merchantStock){

    }
}
