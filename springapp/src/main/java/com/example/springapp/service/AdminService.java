package com.example.springapp.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.springapp.model.Admin;
import com.example.springapp.repository.AdminRepository;

import java.util.List;
import java.util.Optional;

@Service
public class AdminService {

    private final AdminRepository repository;

    public AdminService(AdminRepository repository) {
        this.repository = repository;
    }

    public Admin saveAdmin(Admin admin) {
        return repository.save(admin);
    }

    public List<Admin> getAllAdmins() {
        return repository.findAll();
    }

    // New paginated method
    public Page<Admin> getAllAdmins(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Optional<Admin> getAdminById(Long id) {
        return repository.findById(id);
    }

    public void deleteAdmin(Long id) {
        repository.deleteById(id);
    }

    public Admin updateAdmin(Long id, Admin updated) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setName(updated.getName());
                    existing.setEmail(updated.getEmail());
                    existing.setPassword(updated.getPassword());
                    existing.setPermissions(updated.getPermissions());
                    return repository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Admin not found with id: " + id));
    }

    // New JPQL-based methods with pagination
    public Optional<Admin> getAdminByEmail(String email) {
        return repository.findByEmail(email);
    }

    public Page<Admin> getAdminsByName(String name, Pageable pageable) {
        return repository.findByNameContaining(name, pageable);
    }

    public Page<Admin> getAdminsByPermission(String permission, Pageable pageable) {
        return repository.findByPermissionContaining(permission, pageable);
    }

    public List<Admin> getAdminsByExactPermission(String permission) {
        return repository.findByExactPermission(permission);
    }

    public Page<Admin> getAdminsWithPermissions(Pageable pageable) {
        return repository.findAdminsWithPermissions(pageable);
    }

    public Page<Admin> getAllAdminsOrderByName(Pageable pageable) {
        return repository.findAllOrderByName(pageable);
    }

    public Page<Admin> searchAdminsByKeyword(String keyword, Pageable pageable) {
        return repository.findByKeyword(keyword, pageable);
    }

    public Page<Admin> getAdminsByEmailDomain(String domain, Pageable pageable) {
        return repository.findByEmailDomain(domain, pageable);
    }

    public Page<Admin> getAdminsByMultiplePermissions(String permission1, String permission2, Pageable pageable) {
        return repository.findByMultiplePermissions(permission1, permission2, pageable);
    }
}
