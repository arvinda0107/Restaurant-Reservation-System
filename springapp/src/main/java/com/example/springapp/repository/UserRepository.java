package com.example.springapp.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

import com.example.springapp.model.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long>  {
    
    // JPQL query to find user by email
    @Query("SELECT u FROM User u WHERE u.email = :email")
    Optional<User> findByEmail(@Param("email") String email);

    // JPQL query to find users by role with pagination
    @Query("SELECT u FROM User u WHERE u.role = :role")
    Page<User> findByRole(@Param("role") String role, Pageable pageable);

    // JPQL query to search users by name
    @Query("SELECT u FROM User u WHERE LOWER(u.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<User> findByNameContaining(@Param("keyword") String keyword, Pageable pageable);

    // JPQL query to find users by role and name
    @Query("SELECT u FROM User u WHERE u.role = :role AND LOWER(u.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    Page<User> findByRoleAndName(@Param("role") String role, @Param("name") String name, Pageable pageable);

    // JPQL query to find users with phone number
    @Query("SELECT u FROM User u WHERE u.phone IS NOT NULL AND u.phone != ''")
    Page<User> findUsersWithPhone(Pageable pageable);

    // Native query for complex user search
    @Query(value = "SELECT * FROM app_user WHERE role = :role AND (name LIKE CONCAT('%', :keyword, '%') OR email LIKE CONCAT('%', :keyword, '%'))", nativeQuery = true)
    Page<User> findByRoleAndKeyword(@Param("role") String role, @Param("keyword") String keyword, Pageable pageable);

    // JPQL query to find users by email domain
    @Query("SELECT u FROM User u WHERE u.email LIKE :domain")
    Page<User> findByEmailDomain(@Param("domain") String domain, Pageable pageable);

    // JPQL query to find users without phone
    @Query("SELECT u FROM User u WHERE u.phone IS NULL OR u.phone = ''")
    Page<User> findUsersWithoutPhone(Pageable pageable);

    // JPQL query to find users with specific role and phone
    @Query("SELECT u FROM User u WHERE u.role = :role AND u.phone IS NOT NULL AND u.phone != ''")
    Page<User> findByRoleWithPhone(@Param("role") String role, Pageable pageable);

    // JPQL query to find users ordered by name
    @Query("SELECT u FROM User u ORDER BY u.name ASC")
    Page<User> findAllOrderByName(Pageable pageable);

    // JPQL query to find users ordered by role and name
    @Query("SELECT u FROM User u ORDER BY u.role ASC, u.name ASC")
    Page<User> findAllOrderByRoleAndName(Pageable pageable);

    // JPQL query to find users by phone pattern
    @Query("SELECT u FROM User u WHERE u.phone LIKE :pattern")
    Page<User> findByPhoneLike(@Param("pattern") String pattern, Pageable pageable);

    // JPQL query to find users with multiple roles
    @Query("SELECT u FROM User u WHERE u.role IN :roles")
    Page<User> findByRoles(@Param("roles") List<String> roles, Pageable pageable);

    // Native query for advanced user search
    @Query(value = "SELECT * FROM app_user WHERE " +
                   "(:role IS NULL OR role = :role) AND " +
                   "(:keyword IS NULL OR (name LIKE CONCAT('%', :keyword, '%') OR email LIKE CONCAT('%', :keyword, '%'))) AND " +
                   "(:hasPhone IS NULL OR (:hasPhone = true AND phone IS NOT NULL AND phone != '') OR (:hasPhone = false AND (phone IS NULL OR phone = '')))", 
           nativeQuery = true)
    Page<User> findUsersWithAdvancedSearch(@Param("role") String role,
                                          @Param("keyword") String keyword,
                                          @Param("hasPhone") Boolean hasPhone,
                                          Pageable pageable);
}