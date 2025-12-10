package com.appdevg5.petel.petsylvania.controller;

import com.appdevg5.petel.petsylvania.entity.BookingPetEntity;
import com.appdevg5.petel.petsylvania.service.BookingPetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Arrays; // NEW
import java.util.stream.Collectors; // NEW

@RestController
@RequestMapping("/api/booking-pets") // Unique URL
@CrossOrigin(origins = "http://localhost:3000")
public class BookingPetController {

    @Autowired
    private BookingPetService bpservice;

    @PostMapping
    public BookingPetEntity createBookingPet(@RequestBody BookingPetEntity pet) {
        return bpservice.saveBookingPet(pet);
    }

    @GetMapping
    public List<BookingPetEntity> getAllBookingPets() {
        return bpservice.getAllBookingPets();
    }

    // NEW: Endpoint to fetch multiple pets by ID list (used by ConfirmationPage)
    @GetMapping("/batch")
    public List<BookingPetEntity> getBookingPetsByIds(@RequestParam List<Integer> ids) {
        // Spring automatically converts the comma-separated string from the URL into a List<Integer>
        return bpservice.getBookingPetsByIds(ids);
    }
}