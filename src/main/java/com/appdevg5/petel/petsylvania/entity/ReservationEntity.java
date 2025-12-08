package com.appdevg5.petel.petsylvania.entity;

import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.JoinColumn;
import java.time.LocalDate;

@Entity
public class ReservationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int reservationId;

    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private float totalPrice;
    private String status;

    @ManyToOne
    @JoinColumn(name = "roomId")
    private RoomEntity room;

    @ManyToOne
    @JoinColumn(name = "customerId")
    private CustomerEntity customer;

    @OneToMany(mappedBy = "reservation", cascade = CascadeType.ALL) 
    private List<PetEntity> pets;
    
    public ReservationEntity() { super(); }

    public ReservationEntity(LocalDate checkInDate, LocalDate checkOutDate, float totalPrice, String status, RoomEntity room, CustomerEntity customer) {
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.totalPrice = totalPrice;
        this.status = status;
        this.room = room;
        this.customer = customer;
    }

    public void setPets(List<PetEntity> pets) {
        this.pets = pets;
    }
    public List<PetEntity> getPets() {
        return pets;
    }

    public void setReservationId(int reservationId) { 
        this.reservationId = reservationId; 
    }
    public int getReservationId() { 
        return reservationId; 
    }

    public void setCheckInDate(LocalDate checkInDate) { 
        this.checkInDate = checkInDate; 
    }
    public LocalDate getCheckInDate() { 
        return checkInDate; 
    }

    public void setCheckOutDate(LocalDate checkOutDate) { 
        this.checkOutDate = checkOutDate; 
    }
    public LocalDate getCheckOutDate() { 
        return checkOutDate; 
    }

    public void setTotalPrice(float totalPrice) { 
        this.totalPrice = totalPrice; 
    }
    public float getTotalPrice() { 
        return totalPrice; 
    }

    public void setStatus(String status) { 
        this.status = status; 
    }
    public String getStatus() { 
        return status; 
    }

    public void setRoom(RoomEntity room) { 
        this.room = room; 
    }
    public RoomEntity getRoom() { 
        return room; 
    }
    
    public void setCustomer(CustomerEntity customer) { 
        this.customer = customer; 
    }
    public CustomerEntity getCustomer() { 
        return customer; 
    }
}
