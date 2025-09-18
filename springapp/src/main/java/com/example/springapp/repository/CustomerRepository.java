package com.example.springapp.repository;

import com.example.springapp.model.Customer;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    Page<Customer> findByNameContaining(String name, Pageable pageable);

    Customer findByContact(String contact);

    Page<Customer> findByContactContaining(String contact, Pageable pageable);

    Page<Customer> findByPreferencesContaining(String preference, Pageable pageable);

    @Query("SELECT c FROM Customer c WHERE c.preferences = :preference")
    List<Customer> findByExactPreference(@Param("preference") String preference);

    @Query("SELECT c FROM Customer c WHERE c.name LIKE CONCAT('%', :keyword, '%') OR c.preferences LIKE CONCAT('%', :keyword, '%')")
    Page<Customer> findByKeyword(@Param("keyword") String keyword, Pageable pageable);

    Page<Customer> findAllByOrderByNameAsc(Pageable pageable);

    @Query("SELECT c FROM Customer c WHERE c.contact IS NOT NULL")
    Page<Customer> findCustomersWithContact(Pageable pageable);

    @Query("SELECT c FROM Customer c WHERE c.preferences IS NOT NULL")
    Page<Customer> findCustomersWithPreferences(Pageable pageable);
}
