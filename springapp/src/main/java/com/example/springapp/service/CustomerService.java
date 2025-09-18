package com.example.springapp.service;

import com.example.springapp.model.Customer;
import com.example.springapp.repository.CustomerRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public Customer saveCustomer(Customer customer) {
        return repository.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    // New paginated method
    public Page<Customer> getAllCustomers(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Optional<Customer> getCustomerById(Long id) {
        return repository.findById(id);
    }

    public void deleteCustomer(Long id) {
        repository.deleteById(id);
    }

    public Customer updateCustomer(Long id, Customer updated) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setName(updated.getName());
                    existing.setContact(updated.getContact());
                    existing.setPreferences(updated.getPreferences());
                    return repository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
    }

    // New JPQL-based methods with pagination
    public Page<Customer> getCustomersByName(String name, Pageable pageable) {
        return repository.findByNameContaining(name, pageable);
    }

    public Customer getCustomerByContact(String contact) {
        return repository.findByContact(contact);
    }

    public Page<Customer> getCustomersByContactPattern(String pattern, Pageable pageable) {
        return repository.findByContactContaining(pattern, pageable);
    }

    public Page<Customer> getCustomersWithPreferences(Pageable pageable) {
        return repository.findCustomersWithPreferences(pageable);
    }

    public Page<Customer> getCustomersByPreference(String preference, Pageable pageable) {
        return repository.findByPreferencesContaining(preference, pageable);
    }

    public List<Customer> getCustomersByExactPreference(String preference) {
        return repository.findByExactPreference(preference);
    }

    public Page<Customer> searchCustomersByKeyword(String keyword, Pageable pageable) {
        return repository.findByKeyword(keyword, pageable);
    }

    public Page<Customer> getAllCustomersOrderByName(Pageable pageable) {
        return repository.findAllByOrderByNameAsc(pageable);
    }

    public Page<Customer> getCustomersWithContact(Pageable pageable) {
        return repository.findCustomersWithContact(pageable);
    }
}
