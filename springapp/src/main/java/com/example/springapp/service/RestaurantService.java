package com.example.springapp.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.springapp.model.Restaurant;
import com.example.springapp.repository.RestaurantRepository;

import java.util.List;
import java.util.Optional;

@Service
public class RestaurantService {

    private final RestaurantRepository repository;

    public RestaurantService(RestaurantRepository repository) {
        this.repository = repository;
    }

    public Restaurant saveRestaurant(Restaurant restaurant) {
        return repository.save(restaurant);
    }

    public List<Restaurant> getAllRestaurants() {
        return repository.findAll();
    }

    // New paginated method
    public Page<Restaurant> getAllRestaurants(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Optional<Restaurant> getRestaurantById(Long id) {
        return repository.findById(id);
    }

    public void deleteRestaurant(Long id) {
        repository.deleteById(id);
    }

    public Restaurant updateRestaurant(Long id, Restaurant updated) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setName(updated.getName());
                    existing.setLocation(updated.getLocation());
                    existing.setDescription(updated.getDescription());
                    existing.setImage(updated.getImage());
                    return repository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Restaurant not found with id: " + id));
    }

    // New JPQL-based methods with pagination
    public Page<Restaurant> getRestaurantsByLocation(String location, Pageable pageable) {
        return repository.findByLocation(location, pageable);
    }

    public Page<Restaurant> searchRestaurantsByName(String keyword, Pageable pageable) {
        return repository.findByNameContaining(keyword, pageable);
    }

    public Page<Restaurant> getRestaurantsByLocationAndName(String location, String name, Pageable pageable) {
        return repository.findByLocationAndName(location, name, pageable);
    }

    public Page<Restaurant> searchRestaurantsByLocationAndKeyword(String location, String keyword, Pageable pageable) {
        return repository.findByLocationAndKeyword(location, keyword, pageable);
    }

    // Additional JPQL-based methods with pagination
    public Page<Restaurant> getRestaurantsWithImages(Pageable pageable) {
        return repository.findRestaurantsWithImages(pageable);
    }

    public Page<Restaurant> getRestaurantsByDescription(String keyword, Pageable pageable) {
        return repository.findByDescriptionContaining(keyword, pageable);
    }

    public Page<Restaurant> getAllRestaurantsOrderByName(Pageable pageable) {
        return repository.findAllOrderByName(pageable);
    }

    public Page<Restaurant> getAllRestaurantsOrderByLocationAndName(Pageable pageable) {
        return repository.findAllOrderByLocationAndName(pageable);
    }

    public Page<Restaurant> getRestaurantsByLocationPattern(String locationPattern, Pageable pageable) {
        return repository.findByLocationLike(locationPattern, pageable);
    }

    public Page<Restaurant> searchRestaurantsByNameOrDescription(String keyword, Pageable pageable) {
        return repository.findByNameOrDescriptionContaining(keyword, pageable);
    }

    public Page<Restaurant> searchRestaurantsWithAdvancedSearch(String location, String keyword, Boolean hasImage, Pageable pageable) {
        return repository.findRestaurantsWithAdvancedSearch(location, keyword, hasImage, pageable);
    }
}
