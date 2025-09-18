package com.example.springapp.contorller;

import com.example.springapp.model.Restaurant;
import com.example.springapp.service.RestaurantService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {

    private final RestaurantService service;

    public RestaurantController(RestaurantService service) {
        this.service = service;
    }

    @PostMapping
    public Restaurant createRestaurant(@RequestBody Restaurant restaurant) {
        return service.saveRestaurant(restaurant);
    }

    @GetMapping
    public List<Restaurant> getAllRestaurants() {
        return service.getAllRestaurants();
    }

    // New paginated endpoint
    @GetMapping("/paginated")
    public Page<Restaurant> getAllRestaurantsPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "restaurantId") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
            Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        return service.getAllRestaurants(pageable);
    }

    @GetMapping("/{id}")
    public Optional<Restaurant> getRestaurantById(@PathVariable Long id) {
        return service.getRestaurantById(id);
    }

    @PutMapping("/{id}")
    public Restaurant updateRestaurant(@PathVariable Long id, @RequestBody Restaurant updated) {
        return service.updateRestaurant(id, updated);
    }

    @DeleteMapping("/{id}")
    public void deleteRestaurant(@PathVariable Long id) {
        service.deleteRestaurant(id);
    }

    // New JPQL-based endpoints with pagination
    @GetMapping("/location/{location}")
    public Page<Restaurant> getRestaurantsByLocation(
            @PathVariable String location,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getRestaurantsByLocation(location, pageable);
    }

    @GetMapping("/search")
    public Page<Restaurant> searchRestaurantsByName(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.searchRestaurantsByName(keyword, pageable);
    }

    @GetMapping("/location/{location}/search")
    public Page<Restaurant> getRestaurantsByLocationAndName(
            @PathVariable String location,
            @RequestParam String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getRestaurantsByLocationAndName(location, name, pageable);
    }

    @GetMapping("/complex-search")
    public Page<Restaurant> searchRestaurantsComplex(
            @RequestParam String location,
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.searchRestaurantsByLocationAndKeyword(location, keyword, pageable);
    }

    // Additional JPQL-based endpoints with pagination
    @GetMapping("/with-images")
    public Page<Restaurant> getRestaurantsWithImages(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getRestaurantsWithImages(pageable);
    }

    @GetMapping("/search/description")
    public Page<Restaurant> getRestaurantsByDescription(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getRestaurantsByDescription(keyword, pageable);
    }

    @GetMapping("/ordered/name")
    public Page<Restaurant> getAllRestaurantsOrderByName(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getAllRestaurantsOrderByName(pageable);
    }

    @GetMapping("/ordered/location-name")
    public Page<Restaurant> getAllRestaurantsOrderByLocationAndName(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getAllRestaurantsOrderByLocationAndName(pageable);
    }

    @GetMapping("/search/location-pattern")
    public Page<Restaurant> getRestaurantsByLocationPattern(
            @RequestParam String locationPattern,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getRestaurantsByLocationPattern(locationPattern, pageable);
    }

    @GetMapping("/search/name-or-description")
    public Page<Restaurant> searchRestaurantsByNameOrDescription(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.searchRestaurantsByNameOrDescription(keyword, pageable);
    }

    @GetMapping("/advanced-search")
    public Page<Restaurant> searchRestaurantsWithAdvancedSearch(
            @RequestParam(required = false) String location,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Boolean hasImage,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.searchRestaurantsWithAdvancedSearch(location, keyword, hasImage, pageable);
    }
}
