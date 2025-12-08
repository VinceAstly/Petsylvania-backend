package com.appdevg5.petel.petsylvania.controller;

import com.appdevg5.petel.petsylvania.entity.ReservationEntity;
import com.appdevg5.petel.petsylvania.service.ReservationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservation")
@CrossOrigin(origins = "https://localhost:3000")
public class ReservationController {

    @Autowired
    private ReservationService rserv;

    @GetMapping("/print")
    public String print() {
        return "Hello, Reservation";
    }

    //Create of CRUD
    @PostMapping("/postreservationrecord")
    public ReservationEntity postReservationRecord(@RequestBody ReservationEntity reservation) {
        return rserv.postReservationRecord(reservation);
    }

    //Read all of CRUD
    @GetMapping("/getAllReservation")
    public List<ReservationEntity> getAllReservation() {
        return rserv.getAllReservations();
    }

    //Read by ID
    @GetMapping("/{id}")
    public ReservationEntity getReservationById(@PathVariable Integer id) {
        return rserv.getReservationById(id);
    }

    //Update of CRUD
    @PutMapping("/{id}")
    public ReservationEntity updateReservation(@PathVariable Integer id, @RequestBody ReservationEntity reservation) {
        return rserv.updateReservation(id, reservation);
    }

    //Delete of CRUD
    @DeleteMapping("/{id}")
    public String deleteReservation(@PathVariable Integer id) {
        rserv.deleteReservation(id);
        return "Reservation with id " + id + " deleted successfully.";
    }
}
