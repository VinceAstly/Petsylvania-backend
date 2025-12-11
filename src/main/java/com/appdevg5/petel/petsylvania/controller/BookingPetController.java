package com.appdevg5.petel.petsylvania.controller;

import com.appdevg5.petel.petsylvania.entity.BookingPetEntity;
import com.appdevg5.petel.petsylvania.service.BookingPetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Arrays; 
import java.util.stream.Collectors; 

@RestController
@RequestMapping("/api/booking-pets") 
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

    @GetMapping("/batch")
    public List<BookingPetEntity> getBookingPetsByIds(@RequestParam List<Integer> ids) {
        return bpservice.getBookingPetsByIds(ids);
    }
}