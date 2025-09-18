package com.example.springapp;

import com.example.springapp.model.*;
import com.example.springapp.repository.*;
import com.example.springapp.service.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
public class JPQLPaginationBasicTest {

    @Autowired
    private CustomerRepository customerRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private RestaurantRepository restaurantRepository;
    
    @Autowired
    private TableEntityRepository tableEntityRepository;
    
    @Autowired
    private ReservationRepository reservationRepository;
    
    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private CustomerService customerService;
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private RestaurantService restaurantService;
    
    @Autowired
    private TableEntityService tableEntityService;
    
    @Autowired
    private ReservationService reservationService;
    
    @Autowired
    private AdminService adminService;

    @Test
    void testRepositoriesAreLoaded() {
        assertNotNull(customerRepository);
        assertNotNull(userRepository);
        assertNotNull(restaurantRepository);
        assertNotNull(tableEntityRepository);
        assertNotNull(reservationRepository);
        assertNotNull(adminRepository);
    }

    @Test
    void testServicesAreLoaded() {
        assertNotNull(customerService);
        assertNotNull(userService);
        assertNotNull(restaurantService);
        assertNotNull(tableEntityService);
        assertNotNull(reservationService);
        assertNotNull(adminService);
    }

    @Test
    void testBasicPagination() {
        // Test that pagination methods exist and can be called
        Pageable pageable = PageRequest.of(0, 10);
        
        // These should not throw exceptions even with empty database
        Page<Customer> customers = customerService.getAllCustomers(pageable);
        assertNotNull(customers);
        assertEquals(0, customers.getTotalElements());
        
        Page<User> users = userService.getAllUsers(pageable);
        assertNotNull(users);
        assertEquals(0, users.getTotalElements());
        
        Page<Restaurant> restaurants = restaurantService.getAllRestaurants(pageable);
        assertNotNull(restaurants);
        assertEquals(0, restaurants.getTotalElements());
        
        Page<TableEntity> tables = tableEntityService.getAllTables(pageable);
        assertNotNull(tables);
        assertEquals(0, tables.getTotalElements());
        
        Page<Reservation> reservations = reservationService.getAllReservations(pageable);
        assertNotNull(reservations);
        assertEquals(0, reservations.getTotalElements());
        
        Page<Admin> admins = adminService.getAllAdmins(pageable);
        assertNotNull(admins);
        assertEquals(0, admins.getTotalElements());
    }

    @Test
    void testJPQLQueriesExist() {
        // Test that JPQL query methods exist and can be called
        Pageable pageable = PageRequest.of(0, 10);
        
        // Test customer queries
        Page<Customer> customersByName = customerService.getCustomersByName("test", pageable);
        assertNotNull(customersByName);
        
        Page<Customer> customersWithPreferences = customerService.getCustomersWithPreferences(pageable);
        assertNotNull(customersWithPreferences);
        
        // Test user queries
        Page<User> usersByRole = userService.getUsersByRole("USER", pageable);
        assertNotNull(usersByRole);
        
        Page<User> usersWithPhone = userService.getUsersWithPhone(pageable);
        assertNotNull(usersWithPhone);
        
        // Test restaurant queries
        Page<Restaurant> restaurantsByLocation = restaurantService.getRestaurantsByLocation("NYC", pageable);
        assertNotNull(restaurantsByLocation);
        
        Page<Restaurant> restaurantsWithImages = restaurantService.getRestaurantsWithImages(pageable);
        assertNotNull(restaurantsWithImages);
        
        // Test table queries
        Page<TableEntity> availableTables = tableEntityService.getAvailableTables(pageable);
        assertNotNull(availableTables);
        
        Page<TableEntity> tablesByCapacity = tableEntityService.getTablesByCapacity(2, 4, pageable);
        assertNotNull(tablesByCapacity);
        
        // Test admin queries
        Page<Admin> adminsByName = adminService.getAdminsByName("admin", pageable);
        assertNotNull(adminsByName);
        
        Page<Admin> adminsWithPermissions = adminService.getAdminsWithPermissions(pageable);
        assertNotNull(adminsWithPermissions);
    }

    @Test
    void testAdvancedSearchMethods() {
        Pageable pageable = PageRequest.of(0, 10);
        
        // Test advanced search methods exist
        Page<User> advancedUserSearch = userService.searchUsersWithAdvancedSearch("USER", "test", true, pageable);
        assertNotNull(advancedUserSearch);
        
        Page<Restaurant> advancedRestaurantSearch = restaurantService.searchRestaurantsWithAdvancedSearch("NYC", "pizza", true, pageable);
        assertNotNull(advancedRestaurantSearch);
        
        Page<TableEntity> advancedTableSearch = tableEntityService.searchTablesWithAdvancedSearch(true, 2, 4, "T%", 5L, pageable);
        assertNotNull(advancedTableSearch);
    }

    @Test
    void testStatisticsMethods() {
        // Test that statistics methods exist
        Object[] tableStats = tableEntityService.getTableStatistics();
        assertNotNull(tableStats);
        
        // For reservation statistics, we need date parameters
        java.time.LocalDateTime startDate = java.time.LocalDateTime.now().minusDays(30);
        java.time.LocalDateTime endDate = java.time.LocalDateTime.now().plusDays(30);
        Object[] reservationStats = reservationService.getReservationStatistics(startDate, endDate);
        assertNotNull(reservationStats);
    }
}




