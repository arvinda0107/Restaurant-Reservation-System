package com.example.springapp.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.springapp.model.Admin;
import java.util.List;
import java.util.Optional;

public interface AdminRepository extends JpaRepository<Admin, Long> {

    // JPQL query to find admin by email
    @Query("SELECT a FROM Admin a WHERE a.email = :email")
    Optional<Admin> findByEmail(@Param("email") String email);

    // JPQL query to find admin by name
    @Query("SELECT a FROM Admin a WHERE LOWER(a.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    Page<Admin> findByNameContaining(@Param("name") String name, Pageable pageable);

    // JPQL query to find admins by permission
    @Query("SELECT a FROM Admin a WHERE LOWER(a.permissions) LIKE LOWER(CONCAT('%', :permission, '%'))")
    Page<Admin> findByPermissionContaining(@Param("permission") String permission, Pageable pageable);

    // JPQL query to find admins with specific permission
    @Query("SELECT a FROM Admin a WHERE a.permissions = :permission")
    List<Admin> findByExactPermission(@Param("permission") String permission);

    // JPQL query to find admins with permissions
    @Query("SELECT a FROM Admin a WHERE a.permissions IS NOT NULL AND a.permissions != ''")
    Page<Admin> findAdminsWithPermissions(Pageable pageable);

    // JPQL query to find admins ordered by name
    @Query("SELECT a FROM Admin a ORDER BY a.name ASC")
    Page<Admin> findAllOrderByName(Pageable pageable);

    // Native query for complex admin search
    @Query(value = "SELECT * FROM admin WHERE (name LIKE %:keyword% OR email LIKE %:keyword% OR permissions LIKE %:keyword%)", nativeQuery = true)
    Page<Admin> findByKeyword(@Param("keyword") String keyword, Pageable pageable);

    // JPQL query to find admins by email domain
    @Query("SELECT a FROM Admin a WHERE a.email LIKE :domain")
    Page<Admin> findByEmailDomain(@Param("domain") String domain, Pageable pageable);

    // JPQL query to find admins with multiple permissions
    @Query("SELECT a FROM Admin a WHERE a.permissions LIKE :permission1 AND a.permissions LIKE :permission2")
    Page<Admin> findByMultiplePermissions(@Param("permission1") String permission1, 
                                         @Param("permission2") String permission2, 
                                         Pageable pageable);
}