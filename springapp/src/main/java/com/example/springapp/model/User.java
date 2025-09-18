package com.example.springapp.model;

import jakarta.persistence.*;
import lombok.Data;
@Data
@Entity
@Table(name = "app_user")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    private String name;
    private String email;
    private String password;
    private String phone;
    private String role; // USER / ADMIN
}
    

