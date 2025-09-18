package com.example.springapp.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.springapp.model.Restaurant;
import java.util.List;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long>{

    // JPQL query to find restaurants by location
    @Query("SELECT r FROM Restaurant r WHERE r.location = :location")
    List<Restaurant> findByLocation(@Param("location") String location);

    // JPQL query to find restaurants by location with pagination
    @Query("SELECT r FROM Restaurant r WHERE r.location = :location")
    Page<Restaurant> findByLocation(@Param("location") String location, Pageable pageable);

    // JPQL query to search restaurants by name containing keyword
    @Query("SELECT r FROM Restaurant r WHERE LOWER(r.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<Restaurant> findByNameContaining(@Param("keyword") String keyword, Pageable pageable);

    // JPQL query to find restaurants by location and name
    @Query("SELECT r FROM Restaurant r WHERE r.location = :location AND LOWER(r.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    Page<Restaurant> findByLocationAndName(@Param("location") String location, @Param("name") String name, Pageable pageable);

    // Native query example for complex search
    @Query(value = "SELECT * FROM restaurant WHERE location = :location AND (name LIKE %:keyword% OR description LIKE %:keyword%)", nativeQuery = true)
    Page<Restaurant> findByLocationAndKeyword(@Param("location") String location, @Param("keyword") String keyword, Pageable pageable);

    // JPQL query to find restaurants with images
    @Query("SELECT r FROM Restaurant r WHERE r.image IS NOT NULL AND r.image != ''")
    Page<Restaurant> findRestaurantsWithImages(Pageable pageable);

    // JPQL query to find restaurants by description keyword
    @Query("SELECT r FROM Restaurant r WHERE LOWER(r.description) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<Restaurant> findByDescriptionContaining(@Param("keyword") String keyword, Pageable pageable);

    // JPQL query to find restaurants ordered by name
    @Query("SELECT r FROM Restaurant r ORDER BY r.name ASC")
    Page<Restaurant> findAllOrderByName(Pageable pageable);

    // JPQL query to find restaurants ordered by location
    @Query("SELECT r FROM Restaurant r ORDER BY r.location ASC, r.name ASC")
    Page<Restaurant> findAllOrderByLocationAndName(Pageable pageable);

    // JPQL query to find restaurants with specific location pattern
    @Query("SELECT r FROM Restaurant r WHERE r.location LIKE :locationPattern")
    Page<Restaurant> findByLocationLike(@Param("locationPattern") String locationPattern, Pageable pageable);

    // JPQL query to find restaurants with both name and description search
    @Query("SELECT r FROM Restaurant r WHERE (LOWER(r.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(r.description) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<Restaurant> findByNameOrDescriptionContaining(@Param("keyword") String keyword, Pageable pageable);

    // Native query for advanced restaurant search with multiple criteria
    @Query(value = "SELECT * FROM restaurant WHERE " +
                   "(:location IS NULL OR location = :location) AND " +
                   "(:keyword IS NULL OR (name LIKE %:keyword% OR description LIKE %:keyword%)) AND " +
                   "(:hasImage IS NULL OR (hasImage = true AND image IS NOT NULL AND image != '') OR (hasImage = false AND (image IS NULL OR image = '')))", 
           nativeQuery = true)
    Page<Restaurant> findRestaurantsWithAdvancedSearch(@Param("location") String location,
                                                       @Param("keyword") String keyword,
                                                       @Param("hasImage") Boolean hasImage,
                                                       Pageable pageable);
}