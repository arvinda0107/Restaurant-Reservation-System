package com.example.springapp.contorller;

import com.example.springapp.model.Customer;
import com.example.springapp.service.CustomerService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @PostMapping
    public Customer createCustomer(@RequestBody Customer customer) {
        return service.saveCustomer(customer);
    }

    @GetMapping
    public List<Customer> getAllCustomers() {
        return service.getAllCustomers();
    }

    // New paginated endpoint
    @GetMapping("/paginated")
    public Page<Customer> getAllCustomersPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "customerId") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
            Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        return service.getAllCustomers(pageable);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Long id) {
        return service.getCustomerById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public Customer updateCustomer(@PathVariable Long id, @RequestBody Customer updated) {
        return service.updateCustomer(id, updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
        if (service.getCustomerById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        service.deleteCustomer(id);
        return ResponseEntity.noContent().build();
    }

    // New JPQL-based endpoints with pagination
    @GetMapping("/search/name")
    public Page<Customer> getCustomersByName(
            @RequestParam String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getCustomersByName(name, pageable);
    }

    @GetMapping("/contact/{contact}")
    public ResponseEntity<Customer> getCustomerByContact(@PathVariable String contact) {
        Customer customer = service.getCustomerByContact(contact);
        return customer != null ? ResponseEntity.ok(customer) : ResponseEntity.notFound().build();
    }

    @GetMapping("/search/contact")
    public Page<Customer> getCustomersByContactPattern(
            @RequestParam String pattern,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getCustomersByContactPattern(pattern, pageable);
    }

    @GetMapping("/with-preferences")
    public Page<Customer> getCustomersWithPreferences(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getCustomersWithPreferences(pageable);
    }

    @GetMapping("/search/preference")
    public Page<Customer> getCustomersByPreference(
            @RequestParam String preference,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getCustomersByPreference(preference, pageable);
    }

    @GetMapping("/exact-preference/{preference}")
    public List<Customer> getCustomersByExactPreference(@PathVariable String preference) {
        return service.getCustomersByExactPreference(preference);
    }

    @GetMapping("/search/keyword")
    public Page<Customer> searchCustomersByKeyword(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.searchCustomersByKeyword(keyword, pageable);
    }

    @GetMapping("/ordered/name")
    public Page<Customer> getAllCustomersOrderByName(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getAllCustomersOrderByName(pageable);
    }

    @GetMapping("/with-contact")
    public Page<Customer> getCustomersWithContact(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getCustomersWithContact(pageable);
    }
}

