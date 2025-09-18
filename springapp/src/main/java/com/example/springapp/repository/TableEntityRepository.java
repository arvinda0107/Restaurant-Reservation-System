package com.example.springapp.repository;

import com.example.springapp.model.TableEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface TableEntityRepository extends JpaRepository<TableEntity, Long> {

    // ✅ You can add custom queries if needed
    boolean existsByTableNumber(String tableNumber);

    // JPQL query to find available tables
    @Query("SELECT t FROM TableEntity t WHERE t.available = true")
    Page<TableEntity> findAvailableTables(Pageable pageable);

    // JPQL query to find tables by capacity
    @Query("SELECT t FROM TableEntity t WHERE t.capacity >= :minCapacity AND t.capacity <= :maxCapacity")
    Page<TableEntity> findByCapacityBetween(@Param("minCapacity") int minCapacity, 
                                           @Param("maxCapacity") int maxCapacity, 
                                           Pageable pageable);

    // JPQL query to find available tables by capacity
    @Query("SELECT t FROM TableEntity t WHERE t.available = true AND t.capacity >= :minCapacity")
    Page<TableEntity> findAvailableTablesByCapacity(@Param("minCapacity") int minCapacity, Pageable pageable);

    // JPQL query to find tables by table number pattern
    @Query("SELECT t FROM TableEntity t WHERE t.tableNumber LIKE :pattern")
    Page<TableEntity> findByTableNumberLike(@Param("pattern") String pattern, Pageable pageable);

    // JPQL query to find tables with reservations count
    @Query("SELECT t FROM TableEntity t LEFT JOIN t.reservations r GROUP BY t ORDER BY COUNT(r) DESC")
    Page<TableEntity> findTablesOrderByReservationCount(Pageable pageable);

    // Native query for complex table search
    @Query(value = "SELECT t.* FROM table_entity t " +
                   "LEFT JOIN reservation r ON t.table_id = r.table_id " +
                   "WHERE t.available = :available " +
                   "AND t.capacity >= :minCapacity " +
                   "GROUP BY t.table_id " +
                   "HAVING COUNT(r.reservation_id) < :maxReservations", nativeQuery = true)
    Page<TableEntity> findTablesWithComplexCriteria(@Param("available") boolean available,
                                                    @Param("minCapacity") int minCapacity,
                                                    @Param("maxReservations") long maxReservations,
                                                    Pageable pageable);

    // JPQL query to find tables by exact capacity
    @Query("SELECT t FROM TableEntity t WHERE t.capacity = :capacity")
    Page<TableEntity> findByExactCapacity(@Param("capacity") int capacity, Pageable pageable);

    // JPQL query to find unavailable tables
    @Query("SELECT t FROM TableEntity t WHERE t.available = false")
    Page<TableEntity> findUnavailableTables(Pageable pageable);

    // JPQL query to find tables ordered by capacity
    @Query("SELECT t FROM TableEntity t ORDER BY t.capacity ASC")
    Page<TableEntity> findAllOrderByCapacity(Pageable pageable);

    // JPQL query to find tables ordered by table number
    @Query("SELECT t FROM TableEntity t ORDER BY t.tableNumber ASC")
    Page<TableEntity> findAllOrderByTableNumber(Pageable pageable);

    // JPQL query to find tables with specific capacity range and availability
    @Query("SELECT t FROM TableEntity t WHERE t.capacity BETWEEN :minCapacity AND :maxCapacity AND t.available = :available")
    Page<TableEntity> findByCapacityRangeAndAvailability(@Param("minCapacity") int minCapacity,
                                                         @Param("maxCapacity") int maxCapacity,
                                                         @Param("available") boolean available,
                                                         Pageable pageable);

    // JPQL query to find tables with no reservations
    @Query("SELECT t FROM TableEntity t WHERE t.reservations IS EMPTY")
    Page<TableEntity> findTablesWithNoReservations(Pageable pageable);

    // JPQL query to find tables with reservations count
    @Query("SELECT t FROM TableEntity t WHERE SIZE(t.reservations) > :minReservations")
    Page<TableEntity> findTablesWithMinReservations(@Param("minReservations") int minReservations, Pageable pageable);

    // Native query for table statistics
    @Query(value = "SELECT COUNT(*) as total_tables, " +
                   "AVG(capacity) as avg_capacity, " +
                   "MIN(capacity) as min_capacity, " +
                   "MAX(capacity) as max_capacity, " +
                   "SUM(CASE WHEN available = true THEN 1 ELSE 0 END) as available_tables " +
                   "FROM table_entity", nativeQuery = true)
    Object[] getTableStatistics();

    // Native query for advanced table search with multiple criteria
    @Query(value = "SELECT t.* FROM table_entity t " +
                   "LEFT JOIN reservation r ON t.table_id = r.table_id " +
                   "WHERE (:available IS NULL OR t.available = :available) AND " +
                   "(:minCapacity IS NULL OR t.capacity >= :minCapacity) AND " +
                   "(:maxCapacity IS NULL OR t.capacity <= :maxCapacity) AND " +
                   "(:tableNumberPattern IS NULL OR t.table_number LIKE :tableNumberPattern) " +
                   "GROUP BY t.table_id " +
                   "HAVING (:maxReservations IS NULL OR COUNT(r.reservation_id) <= :maxReservations)", 
           nativeQuery = true)
    Page<TableEntity> findTablesWithAdvancedSearch(@Param("available") Boolean available,
                                                   @Param("minCapacity") Integer minCapacity,
                                                   @Param("maxCapacity") Integer maxCapacity,
                                                   @Param("tableNumberPattern") String tableNumberPattern,
                                                   @Param("maxReservations") Long maxReservations,
                                                   Pageable pageable);

    // JPQL query to find tables by table number pattern with pagination
    @Query("SELECT t FROM TableEntity t WHERE t.tableNumber LIKE :pattern ORDER BY t.tableNumber ASC")
    Page<TableEntity> findByTableNumberPatternOrdered(@Param("pattern") String pattern, Pageable pageable);
}
