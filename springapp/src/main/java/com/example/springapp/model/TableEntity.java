package com.example.springapp.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Data
@Entity
@Table(name = "table_entity") // ✅ avoids reserved keyword conflict
public class TableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long tableId;

    @Column(nullable = false, unique = true)
    private String tableNumber; // ✅ ensure each table has unique number

    private int capacity;

    private boolean available = true; // ✅ default true when a table is created

    @OneToMany(mappedBy = "table", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Reservation> reservations; // ✅ back reference to Reservation
}
