package com.example.springapp.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.springapp.model.Reservation;
import java.time.LocalDateTime;
import java.util.List;

public interface ReservationRepository extends  JpaRepository<Reservation, Long>  {

    // JPQL query to find reservations by user
    @Query("SELECT r FROM Reservation r WHERE r.user.userId = :userId")
    Page<Reservation> findByUserId(@Param("userId") Long userId, Pageable pageable);

    // JPQL query to find reservations by table
    @Query("SELECT r FROM Reservation r WHERE r.table.tableId = :tableId")
    Page<Reservation> findByTableId(@Param("tableId") Long tableId, Pageable pageable);

    // JPQL query to find reservations within a date range
    @Query("SELECT r FROM Reservation r WHERE r.reservationTime BETWEEN :startDate AND :endDate")
    Page<Reservation> findByReservationTimeBetween(@Param("startDate") LocalDateTime startDate, 
                                                   @Param("endDate") LocalDateTime endDate, 
                                                   Pageable pageable);

    // JPQL query to find reservations by number of guests
    @Query("SELECT r FROM Reservation r WHERE r.numberOfGuests >= :minGuests AND r.numberOfGuests <= :maxGuests")
    Page<Reservation> findByNumberOfGuestsBetween(@Param("minGuests") int minGuests, 
                                                  @Param("maxGuests") int maxGuests, 
                                                  Pageable pageable);

    // JPQL query to find upcoming reservations for a user
    @Query("SELECT r FROM Reservation r WHERE r.user.userId = :userId AND r.reservationTime > :currentTime ORDER BY r.reservationTime ASC")
    Page<Reservation> findUpcomingReservationsByUser(@Param("userId") Long userId, 
                                                     @Param("currentTime") LocalDateTime currentTime, 
                                                     Pageable pageable);

    // JPQL query to find reservations with user and table details (JOIN FETCH)
    @Query("SELECT r FROM Reservation r JOIN FETCH r.user u JOIN FETCH r.table t WHERE r.reservationTime BETWEEN :startDate AND :endDate")
    List<Reservation> findReservationsWithDetails(@Param("startDate") LocalDateTime startDate, 
                                                  @Param("endDate") LocalDateTime endDate);

    // Native query for complex reservation search
    @Query(value = "SELECT r.* FROM reservation r " +
                   "JOIN app_user u ON r.user_id = u.user_id " +
                   "JOIN table_entity t ON r.table_id = t.table_id " +
                   "WHERE r.reservation_time BETWEEN :startDate AND :endDate " +
                   "AND u.name LIKE CONCAT('%', :userName, '%') " +
                   "AND t.table_number = :tableNumber", nativeQuery = true)
    Page<Reservation> findReservationsWithComplexSearch(@Param("startDate") LocalDateTime startDate,
                                                        @Param("endDate") LocalDateTime endDate,
                                                        @Param("userName") String userName,
                                                        @Param("tableNumber") String tableNumber,
                                                        Pageable pageable);

    // JPQL query to find past reservations for a user
    @Query("SELECT r FROM Reservation r WHERE r.user.userId = :userId AND r.reservationTime < :currentTime ORDER BY r.reservationTime DESC")
    Page<Reservation> findPastReservationsByUser(@Param("userId") Long userId, 
                                                @Param("currentTime") LocalDateTime currentTime, 
                                                Pageable pageable);

    // JPQL query to find reservations by exact guest count
    @Query("SELECT r FROM Reservation r WHERE r.numberOfGuests = :guestCount")
    Page<Reservation> findByExactGuestCount(@Param("guestCount") int guestCount, Pageable pageable);

    // JPQL query to find reservations for today
    @Query("SELECT r FROM Reservation r WHERE DATE(r.reservationTime) = CURRENT_DATE")
    Page<Reservation> findTodayReservations(Pageable pageable);

    // JPQL query to find reservations for a specific date
    @Query("SELECT r FROM Reservation r WHERE DATE(r.reservationTime) = :date")
    Page<Reservation> findByDate(@Param("date") LocalDateTime date, Pageable pageable);

    // JPQL query to find reservations ordered by time
    @Query("SELECT r FROM Reservation r ORDER BY r.reservationTime ASC")
    Page<Reservation> findAllOrderByTime(Pageable pageable);

    // JPQL query to find reservations ordered by guest count
    @Query("SELECT r FROM Reservation r ORDER BY r.numberOfGuests DESC")
    Page<Reservation> findAllOrderByGuestCount(Pageable pageable);

    // JPQL query to find reservations with user details (JOIN FETCH)
    @Query("SELECT r FROM Reservation r JOIN FETCH r.user WHERE r.reservationTime BETWEEN :startDate AND :endDate")
    List<Reservation> findReservationsWithUserDetails(@Param("startDate") LocalDateTime startDate, 
                                                      @Param("endDate") LocalDateTime endDate);

    // JPQL query to find reservations with table details (JOIN FETCH)
    @Query("SELECT r FROM Reservation r JOIN FETCH r.table WHERE r.reservationTime BETWEEN :startDate AND :endDate")
    List<Reservation> findReservationsWithTableDetails(@Param("startDate") LocalDateTime startDate, 
                                                       @Param("endDate") LocalDateTime endDate);

    // Native query for reservation statistics
    @Query(value = "SELECT COUNT(*) as total_reservations, " +
                   "AVG(number_of_guests) as avg_guests, " +
                   "MIN(reservation_time) as earliest_reservation, " +
                   "MAX(reservation_time) as latest_reservation " +
                   "FROM reservation WHERE reservation_time BETWEEN :startDate AND :endDate", 
           nativeQuery = true)
    Object[] getReservationStatistics(@Param("startDate") LocalDateTime startDate, 
                                     @Param("endDate") LocalDateTime endDate);

    // Native query for advanced reservation search with multiple criteria
    @Query(value = "SELECT r.* FROM reservation r " +
                   "JOIN app_user u ON r.user_id = u.user_id " +
                   "JOIN table_entity t ON r.table_id = t.table_id " +
                   "WHERE (:startDate IS NULL OR r.reservation_time >= :startDate) AND " +
                   "(:endDate IS NULL OR r.reservation_time <= :endDate) AND " +
                   "(:userId IS NULL OR r.user_id = :userId) AND " +
                   "(:tableId IS NULL OR r.table_id = :tableId) AND " +
                   "(:minGuests IS NULL OR r.number_of_guests >= :minGuests) AND " +
                   "(:maxGuests IS NULL OR r.number_of_guests <= :maxGuests)", 
           nativeQuery = true)
    Page<Reservation> findReservationsWithAdvancedSearch(@Param("startDate") LocalDateTime startDate,
                                                         @Param("endDate") LocalDateTime endDate,
                                                         @Param("userId") Long userId,
                                                         @Param("tableId") Long tableId,
                                                         @Param("minGuests") Integer minGuests,
                                                         @Param("maxGuests") Integer maxGuests,
                                                         Pageable pageable);
} 