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

    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private Integer roomId; 

    @ElementCollection
    private List<Integer> serviceIds;

    @ElementCollection
    private List<Integer> bookingPetIds;

    private Integer customerId; 

    private String status; 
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