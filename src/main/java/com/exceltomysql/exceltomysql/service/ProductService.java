package com.exceltomysql.exceltomysql.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.exceltomysql.exceltomysql.Repo.ProductRepository;
import com.exceltomysql.exceltomysql.entity.Product;
import com.exceltomysql.exceltomysql.helper.Helper;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;
    
    public void save(MultipartFile file){
        try{
        Helper.convertExcelToListOfProduct(file.getInputStream());
        }catch(Exception e){
            e.printStackTrace();
        }
    }

   // public List<Product>getAllProducts(){

  //  }
}

