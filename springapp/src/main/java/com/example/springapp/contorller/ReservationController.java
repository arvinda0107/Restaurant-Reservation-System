package com.example.springapp.contorller;

import com.example.springapp.model.Reservation;
import com.example.springapp.service.ReservationService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService service;

    public ReservationController(ReservationService service) {
        this.service = service;
    }

    @PostMapping
    public Reservation createReservation(@RequestBody Reservation reservation) {
        return service.saveReservation(reservation);
    }

    @GetMapping
    public List<Reservation> getAllReservations() {
        return service.getAllReservations();
    }

    // New paginated endpoint
    @GetMapping("/paginated")
    public Page<Reservation> getAllReservationsPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "reservationId") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
            Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        return service.getAllReservations(pageable);
    }

    @GetMapping("/{id}")
    public Optional<Reservation> getReservationById(@PathVariable Long id) {
        return service.getReservationById(id);
    }

    @PutMapping("/{id}")
    public Reservation updateReservation(@PathVariable Long id, @RequestBody Reservation updated) {
        return service.updateReservation(id, updated);
    }

    @DeleteMapping("/{id}")
    public void deleteReservation(@PathVariable Long id) {
        service.deleteReservation(id);
    }

    // New JPQL-based endpoints with pagination
    @GetMapping("/user/{userId}")
    public Page<Reservation> getReservationsByUser(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getReservationsByUser(userId, pageable);
    }

    @GetMapping("/table/{tableId}")
    public Page<Reservation> getReservationsByTable(
            @PathVariable Long tableId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getReservationsByTable(tableId, pageable);
    }

    @GetMapping("/date-range")
    public Page<Reservation> getReservationsByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getReservationsByDateRange(startDate, endDate, pageable);
    }

    @GetMapping("/guest-count")
    public Page<Reservation> getReservationsByGuestCount(
            @RequestParam int minGuests,
            @RequestParam int maxGuests,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getReservationsByGuestCount(minGuests, maxGuests, pageable);
    }

    @GetMapping("/user/{userId}/upcoming")
    public Page<Reservation> getUpcomingReservationsByUser(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getUpcomingReservationsByUser(userId, pageable);
    }

    @GetMapping("/with-details")
    public List<Reservation> getReservationsWithDetails(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        
        return service.getReservationsWithDetails(startDate, endDate);
    }

    @GetMapping("/complex-search")
    public Page<Reservation> searchReservationsComplex(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate,
            @RequestParam String userName,
            @RequestParam String tableNumber,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.searchReservationsComplex(startDate, endDate, userName, tableNumber, pageable);
    }

    // Additional JPQL-based endpoints with pagination
    @GetMapping("/user/{userId}/past")
    public Page<Reservation> getPastReservationsByUser(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getPastReservationsByUser(userId, pageable);
    }

    @GetMapping("/exact-guest-count/{guestCount}")
    public Page<Reservation> getReservationsByExactGuestCount(
            @PathVariable int guestCount,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getReservationsByExactGuestCount(guestCount, pageable);
    }

    @GetMapping("/today")
    public Page<Reservation> getTodayReservations(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getTodayReservations(pageable);
    }

    @GetMapping("/date/{date}")
    public Page<Reservation> getReservationsByDate(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime date,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getReservationsByDate(date, pageable);
    }

    @GetMapping("/ordered/time")
    public Page<Reservation> getAllReservationsOrderByTime(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getAllReservationsOrderByTime(pageable);
    }

    @GetMapping("/ordered/guest-count")
    public Page<Reservation> getAllReservationsOrderByGuestCount(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.getAllReservationsOrderByGuestCount(pageable);
    }

    @GetMapping("/with-user-details")
    public List<Reservation> getReservationsWithUserDetails(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        
        return service.getReservationsWithUserDetails(startDate, endDate);
    }

    @GetMapping("/with-table-details")
    public List<Reservation> getReservationsWithTableDetails(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        
        return service.getReservationsWithTableDetails(startDate, endDate);
    }

    @GetMapping("/statistics")
    public Object[] getReservationStatistics(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        
        return service.getReservationStatistics(startDate, endDate);
    }

    @GetMapping("/advanced-search")
    public Page<Reservation> searchReservationsWithAdvancedSearch(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) Long tableId,
            @RequestParam(required = false) Integer minGuests,
            @RequestParam(required = false) Integer maxGuests,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return service.searchReservationsWithAdvancedSearch(startDate, endDate, userId, tableId, minGuests, maxGuests, pageable);
    }
}
