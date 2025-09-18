package com.example.springapp.contorller;

import com.example.springapp.model.User;
import com.example.springapp.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        return service.saveUser(user);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return service.getAllUsers();
    }

    // New paginated endpoint
    @GetMapping("/paginated")
    public Page<User> getAllUsersPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "userId") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
            Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        return service.getAllUsers(pageable);
    }

    @GetMapping("/{id}")
    public Optional<User> getUserById(@PathVariable Long id) {
        return service.getUserById(id);
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User updated) {
        return service.updateUser(id, updated);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        service.deleteUser(id);
    }

    // New JPQL-based endpoints with pagination
    @GetMapping("/email/{email}")
    public Optional<User> getUserByEmail(@PathVariable String email) {
        return service.getUserByEmail(email);
    }

    @GetMapping("/role/{role}")
    public Page<User> getUsersByRole(
            @PathVariable String role,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getUsersByRole(role, pageable);
    }

    @GetMapping("/search")
    public Page<User> searchUsersByName(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.searchUsersByName(keyword, pageable);
    }

    @GetMapping("/role/{role}/search")
    public Page<User> getUsersByRoleAndName(
            @PathVariable String role,
            @RequestParam String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getUsersByRoleAndName(role, name, pageable);
    }

    @GetMapping("/with-phone")
    public Page<User> getUsersWithPhone(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getUsersWithPhone(pageable);
    }

    @GetMapping("/complex-search")
    public Page<User> searchUsersByRoleAndKeyword(
            @RequestParam String role,
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.searchUsersByRoleAndKeyword(role, keyword, pageable);
    }

    // Additional JPQL-based endpoints with pagination
    @GetMapping("/email-domain/{domain}")
    public Page<User> getUsersByEmailDomain(
            @PathVariable String domain,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getUsersByEmailDomain(domain, pageable);
    }

    @GetMapping("/without-phone")
    public Page<User> getUsersWithoutPhone(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getUsersWithoutPhone(pageable);
    }

    @GetMapping("/role/{role}/with-phone")
    public Page<User> getUsersByRoleWithPhone(
            @PathVariable String role,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getUsersByRoleWithPhone(role, pageable);
    }

    @GetMapping("/ordered/name")
    public Page<User> getAllUsersOrderByName(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getAllUsersOrderByName(pageable);
    }

    @GetMapping("/ordered/role-name")
    public Page<User> getAllUsersOrderByRoleAndName(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getAllUsersOrderByRoleAndName(pageable);
    }

    @GetMapping("/search/phone")
    public Page<User> getUsersByPhonePattern(
            @RequestParam String pattern,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getUsersByPhonePattern(pattern, pageable);
    }

    @GetMapping("/roles")
    public Page<User> getUsersByRoles(
            @RequestParam List<String> roles,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getUsersByRoles(roles, pageable);
    }

    @GetMapping("/advanced-search")
    public Page<User> searchUsersWithAdvancedSearch(
            @RequestParam(required = false) String role,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Boolean hasPhone,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.searchUsersWithAdvancedSearch(role, keyword, hasPhone, pageable);
    }
}
