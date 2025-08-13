package com.exceltomysql.exceltomysql.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exceltomysql.exceltomysql.entity.Product;

public interface ProductRepository extends JpaRepository<Product,Integer>{
    

}
