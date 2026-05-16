package com.muhless.pg_pritani.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="products")

public class Product {
     @Id
     @GeneratedValue(strategy=GenerationType.IDENTITY)
     private  long id;

     @Column (nullable=false)
     private String name;

     @Column (nullable=false)
     private double price;
     
     private String description;
}
