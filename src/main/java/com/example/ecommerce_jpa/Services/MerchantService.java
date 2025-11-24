package com.example.ecommerce_jpa.Services;

import com.example.ecommerce_jpa.Models.Merchant;
import com.example.ecommerce_jpa.Repositories.MerchantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MerchantService {
    private final MerchantRepository merchantRepository;

    public List<Merchant> getAllMerchant(){
        return merchantRepository.findAll();
    }

    public void addMerchant(Merchant merchant){
        merchantRepository.save(merchant);
    }

    public boolean updateMerchant(Integer id,Merchant merchant){
        Merchant oldMerchant = merchantRepository.getById(id);
        if(oldMerchant==null){
            return false;
        }
        oldMerchant.setName(merchant.getName());
        merchantRepository.save(oldMerchant);
        return true;
    }

    public boolean deleteMerchant(Integer id){
        Merchant oldMerchant = merchantRepository.getById(id);
        if(oldMerchant==null){
            return false;
        }
        merchantRepository.delete(oldMerchant);
        return true;
    }
}
