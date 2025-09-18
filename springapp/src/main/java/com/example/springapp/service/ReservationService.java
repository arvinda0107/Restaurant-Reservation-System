
package com.example.springapp.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.springapp.model.Reservation;
import com.example.springapp.repository.ReservationRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ReservationService {

    private final ReservationRepository repository;

    public ReservationService(ReservationRepository repository) {
        this.repository = repository;
    }

    public Reservation saveReservation(Reservation reservation) {
        return repository.save(reservation);
    }

    public List<Reservation> getAllReservations() {
        return repository.findAll();
    }

    // New paginated method
    public Page<Reservation> getAllReservations(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Optional<Reservation> getReservationById(Long id) {
        return repository.findById(id);
    }

    public void deleteReservation(Long id) {
        repository.deleteById(id);
    }

    public Reservation updateReservation(Long id, Reservation updated) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setReservationTime(updated.getReservationTime());
                    existing.setNumberOfGuests(updated.getNumberOfGuests());
                    existing.setUser(updated.getUser());
                    existing.setTable(updated.getTable());
                    return repository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Reservation not found with id: " + id));
    }

    // New JPQL-based methods with pagination
    public Page<Reservation> getReservationsByUser(Long userId, Pageable pageable) {
        return repository.findByUserId(userId, pageable);
    }

    public Page<Reservation> getReservationsByTable(Long tableId, Pageable pageable) {
        return repository.findByTableId(tableId, pageable);
    }

    public Page<Reservation> getReservationsByDateRange(LocalDateTime startDate, LocalDateTime endDate, Pageable pageable) {
        return repository.findByReservationTimeBetween(startDate, endDate, pageable);
    }

    public Page<Reservation> getReservationsByGuestCount(int minGuests, int maxGuests, Pageable pageable) {
        return repository.findByNumberOfGuestsBetween(minGuests, maxGuests, pageable);
    }

    public Page<Reservation> getUpcomingReservationsByUser(Long userId, Pageable pageable) {
        return repository.findUpcomingReservationsByUser(userId, LocalDateTime.now(), pageable);
    }

    public List<Reservation> getReservationsWithDetails(LocalDateTime startDate, LocalDateTime endDate) {
        return repository.findReservationsWithDetails(startDate, endDate);
    }

    public Page<Reservation> searchReservationsComplex(LocalDateTime startDate, LocalDateTime endDate, 
                                                      String userName, String tableNumber, Pageable pageable) {
        return repository.findReservationsWithComplexSearch(startDate, endDate, userName, tableNumber, pageable);
    }

    // Additional JPQL-based methods with pagination
    public Page<Reservation> getPastReservationsByUser(Long userId, Pageable pageable) {
        return repository.findPastReservationsByUser(userId, LocalDateTime.now(), pageable);
    }

    public Page<Reservation> getReservationsByExactGuestCount(int guestCount, Pageable pageable) {
        return repository.findByExactGuestCount(guestCount, pageable);
    }

    public Page<Reservation> getTodayReservations(Pageable pageable) {
        return repository.findTodayReservations(pageable);
    }

    public Page<Reservation> getReservationsByDate(LocalDateTime date, Pageable pageable) {
        return repository.findByDate(date, pageable);
    }

    public Page<Reservation> getAllReservationsOrderByTime(Pageable pageable) {
        return repository.findAllOrderByTime(pageable);
    }

    public Page<Reservation> getAllReservationsOrderByGuestCount(Pageable pageable) {
        return repository.findAllOrderByGuestCount(pageable);
    }

    public List<Reservation> getReservationsWithUserDetails(LocalDateTime startDate, LocalDateTime endDate) {
        return repository.findReservationsWithUserDetails(startDate, endDate);
    }

    public List<Reservation> getReservationsWithTableDetails(LocalDateTime startDate, LocalDateTime endDate) {
        return repository.findReservationsWithTableDetails(startDate, endDate);
    }

    public Object[] getReservationStatistics(LocalDateTime startDate, LocalDateTime endDate) {
        return repository.getReservationStatistics(startDate, endDate);
    }

    public Page<Reservation> searchReservationsWithAdvancedSearch(LocalDateTime startDate, LocalDateTime endDate,
                                                                 Long userId, Long tableId, Integer minGuests,
                                                                 Integer maxGuests, Pageable pageable) {
        return repository.findReservationsWithAdvancedSearch(startDate, endDate, userId, tableId, minGuests, maxGuests, pageable);
    }
}
