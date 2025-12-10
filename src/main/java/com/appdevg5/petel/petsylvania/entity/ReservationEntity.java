package com.appdevg5.petel.petsylvania.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "reservation_entity")
public class ReservationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int reservationId;

    // --- Dates ---
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    
    // --- The Selection (Storing IDs is easier for React) ---
    
    // 1. ROOM: Stores the ID (e.g., 1)
    private Integer roomId; 

    // 2. SERVICES: Stores a list of IDs (e.g., [1, 3, 5])
    @ElementCollection
    private List<Integer> serviceIds;

    // 3. PETS: Stores the IDs of the pets we just saved (e.g., [10, 11])
    @ElementCollection
    private List<Integer> bookingPetIds;

    // 4. CUSTOMER: Keep this if you have a Login system, otherwise optional
    private Integer customerId; 

    private String status; // e.g., "Pending"
    private float totalPrice; 

    public ReservationEntity() { super(); }

    public ReservationEntity(LocalDate checkInDate, LocalDate checkOutDate, Integer roomId, List<Integer> serviceIds, List<Integer> bookingPetIds) {
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.roomId = roomId;
        this.serviceIds = serviceIds;
        this.bookingPetIds = bookingPetIds;
        this.status = "Pending";
    }

    // --- Getters and Setters ---
    public int getReservationId() { return reservationId; }
    public void setReservationId(int reservationId) { this.reservationId = reservationId; }

    public LocalDate getCheckInDate() { return checkInDate; }
    public void setCheckInDate(LocalDate checkInDate) { this.checkInDate = checkInDate; }

    public LocalDate getCheckOutDate() { return checkOutDate; }
    public void setCheckOutDate(LocalDate checkOutDate) { this.checkOutDate = checkOutDate; }

    public Integer getRoomId() { return roomId; }
    public void setRoomId(Integer roomId) { this.roomId = roomId; }

    public List<Integer> getServiceIds() { return serviceIds; }
    public void setServiceIds(List<Integer> serviceIds) { this.serviceIds = serviceIds; }

    public List<Integer> getBookingPetIds() { return bookingPetIds; }
    public void setBookingPetIds(List<Integer> bookingPetIds) { this.bookingPetIds = bookingPetIds; }

    public Integer getCustomerId() { return customerId; }
    public void setCustomerId(Integer customerId) { this.customerId = customerId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public float getTotalPrice() { return totalPrice; }
    public void setTotalPrice(float totalPrice) { this.totalPrice = totalPrice; }
}