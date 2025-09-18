package com.example.springapp.contorller;

import com.example.springapp.model.Admin;
import com.example.springapp.service.AdminService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admins")
public class AdminController {

    private final AdminService service;

    public AdminController(AdminService service) {
        this.service = service;
    }

    @PostMapping
    public Admin createAdmin(@RequestBody Admin admin) {
        return service.saveAdmin(admin);
    }

    @GetMapping
    public List<Admin> getAllAdmins() {
        return service.getAllAdmins();
    }

    // New paginated endpoint
    @GetMapping("/paginated")
    public Page<Admin> getAllAdminsPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "adminId") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
            Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        return service.getAllAdmins(pageable);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Admin> getAdminById(@PathVariable Long id) {
        return service.getAdminById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public Admin updateAdmin(@PathVariable Long id, @RequestBody Admin updated) {
        return service.updateAdmin(id, updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAdmin(@PathVariable Long id) {
        if (service.getAdminById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        service.deleteAdmin(id);
        return ResponseEntity.noContent().build();
    }

    // New JPQL-based endpoints with pagination
    @GetMapping("/email/{email}")
    public ResponseEntity<Admin> getAdminByEmail(@PathVariable String email) {
        return service.getAdminByEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search/name")
    public Page<Admin> getAdminsByName(
            @RequestParam String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getAdminsByName(name, pageable);
    }

    @GetMapping("/search/permission")
    public Page<Admin> getAdminsByPermission(
            @RequestParam String permission,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getAdminsByPermission(permission, pageable);
    }

    @GetMapping("/exact-permission/{permission}")
    public List<Admin> getAdminsByExactPermission(@PathVariable String permission) {
        return service.getAdminsByExactPermission(permission);
    }

    @GetMapping("/with-permissions")
    public Page<Admin> getAdminsWithPermissions(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getAdminsWithPermissions(pageable);
    }

    @GetMapping("/ordered/name")
    public Page<Admin> getAllAdminsOrderByName(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getAllAdminsOrderByName(pageable);
    }

    @GetMapping("/search/keyword")
    public Page<Admin> searchAdminsByKeyword(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.searchAdminsByKeyword(keyword, pageable);
    }

    @GetMapping("/email-domain/{domain}")
    public Page<Admin> getAdminsByEmailDomain(
            @PathVariable String domain,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getAdminsByEmailDomain(domain, pageable);
    }

    @GetMapping("/multiple-permissions")
    public Page<Admin> getAdminsByMultiplePermissions(
            @RequestParam String permission1,
            @RequestParam String permission2,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getAdminsByMultiplePermissions(permission1, permission2, pageable);
    }
}
