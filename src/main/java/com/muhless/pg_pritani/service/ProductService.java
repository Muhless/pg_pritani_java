package com.muhless.pg_pritani.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.muhless.pg_pritani.model.Product;
import com.muhless.pg_pritani.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {
     private final ProductRepository productRepository;

     public List<Product>findAll() {
          return productRepository.findAll();
     }

     public Optional<Product>findById(long id){
          return productRepository.findById(id);
     }

     public Product save(Product product) {
          return productRepository.save(product);
     }

     public void deleteById(long id) {
          productRepository.deleteById(id);
     }
}
