package com.muhless.pg_pritani.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.muhless.pg_pritani.model.Product;

@Repository
public interface  ProductRepository extends JpaRepository<Product, Long>  {
     
}
