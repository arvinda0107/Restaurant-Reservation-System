package com.example.springapp.model;

import jakarta.persistence.*;
import lombok.Data;
@Data
@Entity
public class Restaurant  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long restaurantId;

    private String name;
    private String location;
    private String description;
    private String image;
}
    
