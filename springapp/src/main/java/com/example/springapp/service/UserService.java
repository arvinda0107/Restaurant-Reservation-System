package com.example.springapp.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.springapp.model.User;
import com.example.springapp.repository.UserRepository;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    // CREATE or UPDATE
    public User saveUser(User user) {
        return repository.save(user);
    }

    // READ all
    public List<User> getAllUsers() {
        return repository.findAll();
    }

    // New paginated method
    public Page<User> getAllUsers(Pageable pageable) {
        return repository.findAll(pageable);
    }

    // READ by ID
    public Optional<User> getUserById(Long id) {
        return repository.findById(id);
    }

    // DELETE
    public void deleteUser(Long id) {
        repository.deleteById(id);
    }

    public User updateUser(Long id, User updated) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setName(updated.getName());
                    existing.setEmail(updated.getEmail());
                    existing.setPassword(updated.getPassword());
                    existing.setPhone(updated.getPhone());
                    existing.setRole(updated.getRole());
                    return repository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    // New JPQL-based methods with pagination
    public Optional<User> getUserByEmail(String email) {
        return repository.findByEmail(email);
    }

    public Page<User> getUsersByRole(String role, Pageable pageable) {
        return repository.findByRole(role, pageable);
    }

    public Page<User> searchUsersByName(String keyword, Pageable pageable) {
        return repository.findByNameContaining(keyword, pageable);
    }

    public Page<User> getUsersByRoleAndName(String role, String name, Pageable pageable) {
        return repository.findByRoleAndName(role, name, pageable);
    }

    public Page<User> getUsersWithPhone(Pageable pageable) {
        return repository.findUsersWithPhone(pageable);
    }

    public Page<User> searchUsersByRoleAndKeyword(String role, String keyword, Pageable pageable) {
        return repository.findByRoleAndKeyword(role, keyword, pageable);
    }

    // Additional JPQL-based methods with pagination
    public Page<User> getUsersByEmailDomain(String domain, Pageable pageable) {
        return repository.findByEmailDomain(domain, pageable);
    }

    public Page<User> getUsersWithoutPhone(Pageable pageable) {
        return repository.findUsersWithoutPhone(pageable);
    }

    public Page<User> getUsersByRoleWithPhone(String role, Pageable pageable) {
        return repository.findByRoleWithPhone(role, pageable);
    }

    public Page<User> getAllUsersOrderByName(Pageable pageable) {
        return repository.findAllOrderByName(pageable);
    }

    public Page<User> getAllUsersOrderByRoleAndName(Pageable pageable) {
        return repository.findAllOrderByRoleAndName(pageable);
    }

    public Page<User> getUsersByPhonePattern(String pattern, Pageable pageable) {
        return repository.findByPhoneLike(pattern, pageable);
    }

    public Page<User> getUsersByRoles(List<String> roles, Pageable pageable) {
        return repository.findByRoles(roles, pageable);
    }

    public Page<User> searchUsersWithAdvancedSearch(String role, String keyword, Boolean hasPhone, Pageable pageable) {
        return repository.findUsersWithAdvancedSearch(role, keyword, hasPhone, pageable);
    }
}
