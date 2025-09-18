package com.example.springapp;

import com.example.springapp.model.Restaurant;
import com.example.springapp.repository.RestaurantRepository;
import com.example.springapp.service.RestaurantService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class PaginationTest {

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private RestaurantService restaurantService;

    @Test
    void testPaginationFunctionality() {
        // Create test data
        Restaurant restaurant1 = new Restaurant();
        restaurant1.setName("Test Restaurant 1");
        restaurant1.setLocation("New York");
        restaurant1.setDescription("Test description 1");
        restaurantRepository.save(restaurant1);

        Restaurant restaurant2 = new Restaurant();
        restaurant2.setName("Test Restaurant 2");
        restaurant2.setLocation("Los Angeles");
        restaurant2.setDescription("Test description 2");
        restaurantRepository.save(restaurant2);

        Restaurant restaurant3 = new Restaurant();
        restaurant3.setName("Test Restaurant 3");
        restaurant3.setLocation("New York");
        restaurant3.setDescription("Test description 3");
        restaurantRepository.save(restaurant3);

        // Test pagination
        Pageable pageable = PageRequest.of(0, 2);
        Page<Restaurant> page = restaurantService.getAllRestaurants(pageable);

        // Assertions
        assertNotNull(page);
        assertEquals(2, page.getSize());
        assertEquals(0, page.getNumber());
        assertTrue(page.getTotalElements() >= 3);
        assertTrue(page.getTotalPages() >= 2);
        assertTrue(page.hasNext());
        assertTrue(page.isFirst());
    }

    @Test
    void testJPQLQueryWithPagination() {
        // Create test data
        Restaurant restaurant1 = new Restaurant();
        restaurant1.setName("Pizza Palace");
        restaurant1.setLocation("New York");
        restaurant1.setDescription("Best pizza in town");
        restaurantRepository.save(restaurant1);

        Restaurant restaurant2 = new Restaurant();
        restaurant2.setName("Burger King");
        restaurant2.setLocation("Los Angeles");
        restaurant2.setDescription("Great burgers");
        restaurantRepository.save(restaurant2);

        // Test JPQL query with pagination
        Pageable pageable = PageRequest.of(0, 10);
        Page<Restaurant> nyRestaurants = restaurantService.getRestaurantsByLocation("New York", pageable);

        // Assertions
        assertNotNull(nyRestaurants);
        assertTrue(nyRestaurants.getTotalElements() >= 1);
        
        // Verify all restaurants are from New York
        nyRestaurants.getContent().forEach(restaurant -> 
            assertEquals("New York", restaurant.getLocation())
        );
    }

    @Test
    void testSearchWithPagination() {
        // Create test data
        Restaurant restaurant1 = new Restaurant();
        restaurant1.setName("Italian Bistro");
        restaurant1.setLocation("New York");
        restaurant1.setDescription("Authentic Italian food");
        restaurantRepository.save(restaurant1);

        Restaurant restaurant2 = new Restaurant();
        restaurant2.setName("Italian Garden");
        restaurant2.setLocation("Chicago");
        restaurant2.setDescription("Fresh Italian cuisine");
        restaurantRepository.save(restaurant2);

        // Test search with pagination
        Pageable pageable = PageRequest.of(0, 10);
        Page<Restaurant> searchResults = restaurantService.searchRestaurantsByName("Italian", pageable);

        // Assertions
        assertNotNull(searchResults);
        assertTrue(searchResults.getTotalElements() >= 2);
        
        // Verify all results contain "Italian" in the name
        searchResults.getContent().forEach(restaurant -> 
            assertTrue(restaurant.getName().toLowerCase().contains("italian"))
        );
    }
}




