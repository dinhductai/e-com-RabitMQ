package com.ecommerce.inventory.domain;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "products")
@Data
public class Product {
    @Id
    private String productId;
    private int stock;
}