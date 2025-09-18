package com.example.springapp.model;

import jakarta.persistence.*;
import lombok.Data;
@Data
@Entity
public class Admin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long adminId;

    private String name;
    private String email;
    private String password;
    private String permissions;
}
    




