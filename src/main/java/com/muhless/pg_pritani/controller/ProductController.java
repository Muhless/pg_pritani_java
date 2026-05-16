package com.muhless.pg_pritani.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.muhless.pg_pritani.model.Product;
import com.muhless.pg_pritani.service.ProductService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
     private final ProductService productService;

     @GetMapping
     public ResponseEntity<List<Product>> findAll() {
          return ResponseEntity.ok(productService.findAll());
     }

     @GetMapping("/{id}")
     public ResponseEntity<Product> findById(@PathVariable long id) {
          return productService.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
     }

     @PostMapping
     public ResponseEntity<Product> create(@RequestBody Product product) {
          return ResponseEntity.ok(productService.save(product));
     }

     @PutMapping("/{id}")
     public ResponseEntity<Product> Update(@PathVariable long id, @RequestBody Product product) {
          return productService.findById(id).map(existing -> {
               product.setId(id);
               return ResponseEntity.ok(productService.save(product));
          })
                    .orElse(ResponseEntity.notFound().build());
     }

     @DeleteMapping("/{id}")
     public  ResponseEntity<Void> delete(@PathVariable Long  id) {
          return productService.findById(id).map(existing -> {
               productService.deleteById(id);
               return ResponseEntity.ok().<Void>build();
          })
          .orElse(ResponseEntity.notFound().<Void>build());
     }
}
