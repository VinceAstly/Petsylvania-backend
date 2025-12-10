package com.appdevg5.petel.petsylvania.service;

import com.appdevg5.petel.petsylvania.entity.ReservationEntity;
import com.appdevg5.petel.petsylvania.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ReservationService {

    @Autowired
    private ReservationRepository rrepo;

    // Create
    public ReservationEntity createReservation(ReservationEntity reservation) {
        // We don't need manual loops anymore because we are just saving IDs!
        return rrepo.save(reservation);
    }

    // Read All
    public List<ReservationEntity> getAllReservations() {
        return rrepo.findAll();
    }

    // Read by ID
    public ReservationEntity getReservationById(int id) {
        return rrepo.findById(id).orElse(null);
    }

    // Update
    public ReservationEntity updateReservation(int id, ReservationEntity details) {
        ReservationEntity reservation = rrepo.findById(id).orElseThrow(() ->
                new RuntimeException("Reservation not found with id: " + id));

        // Update standard fields
        reservation.setCheckInDate(details.getCheckInDate());
        reservation.setCheckOutDate(details.getCheckOutDate());
        reservation.setStatus(details.getStatus());
        reservation.setTotalPrice(details.getTotalPrice());

        // Update the Choices (IDs)
        reservation.setRoomId(details.getRoomId());
        reservation.setServiceIds(details.getServiceIds());
        reservation.setBookingPetIds(details.getBookingPetIds());

        return rrepo.save(reservation);
    }

    // Delete
    public void deleteReservation(int id) {
        rrepo.deleteById(id);
    }
}