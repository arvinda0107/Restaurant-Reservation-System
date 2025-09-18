package com.example.springapp.service;

import com.example.springapp.model.TableEntity;
import com.example.springapp.repository.TableEntityRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TableEntityService {

    private final TableEntityRepository tableEntityRepository;

    public TableEntityService(TableEntityRepository tableEntityRepository) {
        this.tableEntityRepository = tableEntityRepository;
    }

    // ✅ Create or Update Table
    public TableEntity saveTable(TableEntity table) {
        return tableEntityRepository.save(table);
    }

    // ✅ Get All Tables
    public List<TableEntity> getAllTables() {
        return tableEntityRepository.findAll();
    }

    // New paginated method
    public Page<TableEntity> getAllTables(Pageable pageable) {
        return tableEntityRepository.findAll(pageable);
    }

    // ✅ Get Table by ID
    public Optional<TableEntity> getTableById(Long id) {
        return tableEntityRepository.findById(id);
    }

    // ✅ Delete Table
    public void deleteTable(Long id) {
        tableEntityRepository.deleteById(id);
    }

    // ✅ Check if table exists by number
    public boolean existsByTableNumber(String tableNumber) {
        return tableEntityRepository.existsByTableNumber(tableNumber);
    }

    // New JPQL-based methods with pagination
    public Page<TableEntity> getAvailableTables(Pageable pageable) {
        return tableEntityRepository.findAvailableTables(pageable);
    }

    public Page<TableEntity> getTablesByCapacity(int minCapacity, int maxCapacity, Pageable pageable) {
        return tableEntityRepository.findByCapacityBetween(minCapacity, maxCapacity, pageable);
    }

    public Page<TableEntity> getAvailableTablesByCapacity(int minCapacity, Pageable pageable) {
        return tableEntityRepository.findAvailableTablesByCapacity(minCapacity, pageable);
    }

    public Page<TableEntity> getTablesByNumberPattern(String pattern, Pageable pageable) {
        return tableEntityRepository.findByTableNumberLike(pattern, pageable);
    }

    public Page<TableEntity> getTablesOrderByReservationCount(Pageable pageable) {
        return tableEntityRepository.findTablesOrderByReservationCount(pageable);
    }

    public Page<TableEntity> getTablesWithComplexCriteria(boolean available, int minCapacity, long maxReservations, Pageable pageable) {
        return tableEntityRepository.findTablesWithComplexCriteria(available, minCapacity, maxReservations, pageable);
    }

    // Additional JPQL-based methods with pagination
    public Page<TableEntity> getTablesByExactCapacity(int capacity, Pageable pageable) {
        return tableEntityRepository.findByExactCapacity(capacity, pageable);
    }

    public Page<TableEntity> getUnavailableTables(Pageable pageable) {
        return tableEntityRepository.findUnavailableTables(pageable);
    }

    public Page<TableEntity> getAllTablesOrderByCapacity(Pageable pageable) {
        return tableEntityRepository.findAllOrderByCapacity(pageable);
    }

    public Page<TableEntity> getAllTablesOrderByTableNumber(Pageable pageable) {
        return tableEntityRepository.findAllOrderByTableNumber(pageable);
    }

    public Page<TableEntity> getTablesByCapacityRangeAndAvailability(int minCapacity, int maxCapacity, boolean available, Pageable pageable) {
        return tableEntityRepository.findByCapacityRangeAndAvailability(minCapacity, maxCapacity, available, pageable);
    }

    public Page<TableEntity> getTablesWithNoReservations(Pageable pageable) {
        return tableEntityRepository.findTablesWithNoReservations(pageable);
    }

    public Page<TableEntity> getTablesWithMinReservations(int minReservations, Pageable pageable) {
        return tableEntityRepository.findTablesWithMinReservations(minReservations, pageable);
    }

    public Object[] getTableStatistics() {
        return tableEntityRepository.getTableStatistics();
    }

    public Page<TableEntity> searchTablesWithAdvancedSearch(Boolean available, Integer minCapacity, Integer maxCapacity,
                                                           String tableNumberPattern, Long maxReservations, Pageable pageable) {
        return tableEntityRepository.findTablesWithAdvancedSearch(available, minCapacity, maxCapacity, tableNumberPattern, maxReservations, pageable);
    }

    public Page<TableEntity> getTablesByTableNumberPatternOrdered(String pattern, Pageable pageable) {
        return tableEntityRepository.findByTableNumberPatternOrdered(pattern, pageable);
    }
}
