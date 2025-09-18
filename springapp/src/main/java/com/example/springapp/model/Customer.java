package com.example.springapp.model;

import jakarta.persistence.*;
import lombok.Data;
@Data
@Entity
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    private String name;
    private String contact;
    private String preferences;
}