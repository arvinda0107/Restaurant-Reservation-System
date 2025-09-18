package com.example.springapp.contorller;

import com.example.springapp.model.TableEntity;
import com.example.springapp.service.TableEntityService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tables")  // Base URL for all Table APIs
public class TableEntityController {

    private final TableEntityService tableEntityService;

    public TableEntityController(TableEntityService tableEntityService) {
        this.tableEntityService = tableEntityService;
    }

    // ✅ Create a new table
    @PostMapping
    public ResponseEntity<TableEntity> createTable(@RequestBody TableEntity table) {
        if (tableEntityService.existsByTableNumber(table.getTableNumber())) {
            return ResponseEntity.badRequest().build(); // Duplicate table number
        }
        TableEntity savedTable = tableEntityService.saveTable(table);
        return ResponseEntity.ok(savedTable);
    }

    // ✅ Get all tables
    @GetMapping
    public ResponseEntity<List<TableEntity>> getAllTables() {
        return ResponseEntity.ok(tableEntityService.getAllTables());
    }

    // New paginated endpoint
    @GetMapping("/paginated")
    public Page<TableEntity> getAllTablesPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "tableId") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
            Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        return tableEntityService.getAllTables(pageable);
    }

    // ✅ Get a table by ID
    @GetMapping("/{id}")
    public ResponseEntity<TableEntity> getTableById(@PathVariable Long id) {
        return tableEntityService.getTableById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ Update a table
    @PutMapping("/{id}")
    public ResponseEntity<TableEntity> updateTable(@PathVariable Long id, @RequestBody TableEntity updatedTable) {
        return tableEntityService.getTableById(id)
                .map(existingTable -> {
                    existingTable.setTableNumber(updatedTable.getTableNumber());
                    existingTable.setCapacity(updatedTable.getCapacity());
                    existingTable.setAvailable(updatedTable.isAvailable());
                    return ResponseEntity.ok(tableEntityService.saveTable(existingTable));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ Delete a table
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTable(@PathVariable Long id) {
        if (tableEntityService.getTableById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        tableEntityService.deleteTable(id);
        return ResponseEntity.noContent().build();
    }

    // New JPQL-based endpoints with pagination
    @GetMapping("/available")
    public Page<TableEntity> getAvailableTables(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return tableEntityService.getAvailableTables(pageable);
    }

    @GetMapping("/capacity")
    public Page<TableEntity> getTablesByCapacity(
            @RequestParam int minCapacity,
            @RequestParam int maxCapacity,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return tableEntityService.getTablesByCapacity(minCapacity, maxCapacity, pageable);
    }

    @GetMapping("/available/capacity")
    public Page<TableEntity> getAvailableTablesByCapacity(
            @RequestParam int minCapacity,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return tableEntityService.getAvailableTablesByCapacity(minCapacity, pageable);
    }

    @GetMapping("/search")
    public Page<TableEntity> getTablesByNumberPattern(
            @RequestParam String pattern,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return tableEntityService.getTablesByNumberPattern(pattern, pageable);
    }

    @GetMapping("/popular")
    public Page<TableEntity> getTablesOrderByReservationCount(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return tableEntityService.getTablesOrderByReservationCount(pageable);
    }

    @GetMapping("/complex-search")
    public Page<TableEntity> getTablesWithComplexCriteria(
            @RequestParam boolean available,
            @RequestParam int minCapacity,
            @RequestParam long maxReservations,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return tableEntityService.getTablesWithComplexCriteria(available, minCapacity, maxReservations, pageable);
    }

    // Additional JPQL-based endpoints with pagination
    @GetMapping("/exact-capacity/{capacity}")
    public Page<TableEntity> getTablesByExactCapacity(
            @PathVariable int capacity,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return tableEntityService.getTablesByExactCapacity(capacity, pageable);
    }

    @GetMapping("/unavailable")
    public Page<TableEntity> getUnavailableTables(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return tableEntityService.getUnavailableTables(pageable);
    }

    @GetMapping("/ordered/capacity")
    public Page<TableEntity> getAllTablesOrderByCapacity(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return tableEntityService.getAllTablesOrderByCapacity(pageable);
    }

    @GetMapping("/ordered/table-number")
    public Page<TableEntity> getAllTablesOrderByTableNumber(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return tableEntityService.getAllTablesOrderByTableNumber(pageable);
    }

    @GetMapping("/capacity-range")
    public Page<TableEntity> getTablesByCapacityRangeAndAvailability(
            @RequestParam int minCapacity,
            @RequestParam int maxCapacity,
            @RequestParam boolean available,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return tableEntityService.getTablesByCapacityRangeAndAvailability(minCapacity, maxCapacity, available, pageable);
    }

    @GetMapping("/no-reservations")
    public Page<TableEntity> getTablesWithNoReservations(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return tableEntityService.getTablesWithNoReservations(pageable);
    }

    @GetMapping("/min-reservations/{minReservations}")
    public Page<TableEntity> getTablesWithMinReservations(
            @PathVariable int minReservations,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return tableEntityService.getTablesWithMinReservations(minReservations, pageable);
    }

    @GetMapping("/statistics")
    public Object[] getTableStatistics() {
        return tableEntityService.getTableStatistics();
    }

    @GetMapping("/advanced-search")
    public Page<TableEntity> searchTablesWithAdvancedSearch(
            @RequestParam(required = false) Boolean available,
            @RequestParam(required = false) Integer minCapacity,
            @RequestParam(required = false) Integer maxCapacity,
            @RequestParam(required = false) String tableNumberPattern,
            @RequestParam(required = false) Long maxReservations,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return tableEntityService.searchTablesWithAdvancedSearch(available, minCapacity, maxCapacity, tableNumberPattern, maxReservations, pageable);
    }

    @GetMapping("/search/pattern-ordered")
    public Page<TableEntity> getTablesByTableNumberPatternOrdered(
            @RequestParam String pattern,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return tableEntityService.getTablesByTableNumberPatternOrdered(pattern, pageable);
    }
}
