package com.appdevg5.petel.petsylvania.service;

import com.appdevg5.petel.petsylvania.entity.BookingPetEntity;
import com.appdevg5.petel.petsylvania.repository.BookingPetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookingPetService {

    @Autowired
    private BookingPetRepository bprepo;

    // Save a Pet attached to a booking
    public BookingPetEntity saveBookingPet(BookingPetEntity pet) {
        return bprepo.save(pet);
    }

    public List<BookingPetEntity> getAllBookingPets() {
        return bprepo.findAll();
    }

    // NEW: Get multiple pets by a list of IDs
    public List<BookingPetEntity> getBookingPetsByIds(List<Integer> ids) {
        return bprepo.findAllById(ids);
    }
}