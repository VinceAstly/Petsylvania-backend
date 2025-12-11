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

    //Create of CRUD
    public ReservationEntity createReservation(ReservationEntity reservation) {
        return rrepo.save(reservation);
    }

    //Read All of CRUD
    public List<ReservationEntity> getAllReservations() {
        return rrepo.findAll();
    }

    //Read by ID
    public ReservationEntity getReservationById(int id) {
        return rrepo.findById(id).orElse(null);
    }

    //Update of CRUD
    public ReservationEntity updateReservation(int id, ReservationEntity details) {
        ReservationEntity reservation = rrepo.findById(id).orElseThrow(() ->
                new RuntimeException("Reservation not found with id: " + id));

        reservation.setCheckInDate(details.getCheckInDate());
        reservation.setCheckOutDate(details.getCheckOutDate());
        reservation.setStatus(details.getStatus());
        reservation.setTotalPrice(details.getTotalPrice());
        reservation.setRoomId(details.getRoomId());
        reservation.setServiceIds(details.getServiceIds());
        reservation.setBookingPetIds(details.getBookingPetIds());

        return rrepo.save(reservation);
    }

    //Delete of CRUD
    public void deleteReservation(int id) {
        rrepo.deleteById(id);
    }
}