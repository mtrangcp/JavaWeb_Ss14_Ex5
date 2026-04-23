package com.demo.ex5.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Product {
    @Id
    private Long id;

    private String name;

    private int stock;
    private double price;

    @ManyToOne
    private Vendor vendor;

    @Version
    private int version;
}