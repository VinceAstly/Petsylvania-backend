package com.appdevg5.petel.petsylvania.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "booking_pet_entity") // Different table name
public class BookingPetEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int bookingPetId;

    // Matches Frontend Input: { name, type, breed, age }
    private String name;
    private String type;  // e.g., Dog, Cat
    private String breed;
    private String age;   

    public BookingPetEntity() { super(); }

    public BookingPetEntity(String name, String type, String breed, String age) {
        this.name = name;
        this.type = type;
        this.breed = breed;
        this.age = age;
    }

    // Getters and Setters
    public int getBookingPetId() { return bookingPetId; }
    public void setBookingPetId(int bookingPetId) { this.bookingPetId = bookingPetId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getBreed() { return breed; }
    public void setBreed(String breed) { this.breed = breed; }

    public String getAge() { return age; }
    public void setAge(String age) { this.age = age; }
}