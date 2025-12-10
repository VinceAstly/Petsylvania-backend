package com.appdevg5.petel.petsylvania.controller;

import com.appdevg5.petel.petsylvania.entity.ReservationEntity;
import com.appdevg5.petel.petsylvania.service.PriceCalculationService;
import com.appdevg5.petel.petsylvania.service.ReservationService;
import com.appdevg5.petel.petsylvania.dto.PriceSummary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus; 
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reservations") // Standardized to Plural
@CrossOrigin(origins = "http://localhost:3000") // Fixed http vs https
public class ReservationController {

    @Autowired
    private ReservationService rserv;

    @Autowired
    private PriceCalculationService priceCalculationService; // NEW: Inject Price Service

    // Create
    @PostMapping
    public ResponseEntity<?> createReservation(@RequestBody ReservationEntity reservation) {
         // 1. Validate mandatory fields
        if (reservation.getRoomId() == null || reservation.getCheckInDate() == null || reservation.getCheckOutDate() == null) {
            return new ResponseEntity<>("Room, check-in, and check-out dates are required.", HttpStatus.BAD_REQUEST);
        }

        // 2. Calculate Price
        PriceSummary prices = priceCalculationService.calculatePrice(
            reservation.getRoomId(),
            reservation.getServiceIds(),
            reservation.getCheckInDate(),
            reservation.getCheckOutDate()
        );

        // 3. Update Reservation Entity with Calculated Price
        reservation.setTotalPrice(prices.getTotalPrice());
        
        // 4. Set Status and Save
        reservation.setStatus("Pending"); // Ensure consistent status
        ReservationEntity savedReservation = rserv.createReservation(reservation);

        // Return the saved reservation to the frontend
        return new ResponseEntity<>(savedReservation, HttpStatus.CREATED);
    }

    // Read All
    @GetMapping
    public List<ReservationEntity> getAllReservations() {
        return rserv.getAllReservations();
    }

    // Read by ID
    @GetMapping("/{id}")
    public ReservationEntity getReservationById(@PathVariable Integer id) {
        return rserv.getReservationById(id);
    }

    // Update
    @PutMapping("/{id}")
    public ReservationEntity updateReservation(@PathVariable Integer id, @RequestBody ReservationEntity reservation) {
        return rserv.updateReservation(id, reservation);
    }

    // Delete
    @DeleteMapping("/{id}")
    public String deleteReservation(@PathVariable Integer id) {
        rserv.deleteReservation(id);
        return "Reservation with id " + id + " deleted successfully.";
    }
}