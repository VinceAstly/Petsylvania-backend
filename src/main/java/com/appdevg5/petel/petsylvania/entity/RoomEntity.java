package com.appdevg5.petel.petsylvania.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class RoomEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int roomId;

    private String roomType;
    private int capacity;
    private float pricePerNight;
    private String availabilityStatus;

    public RoomEntity() { 
        super(); 
    }

    public RoomEntity(String roomType, int capacity, float pricePerNight, String availabilityStatus) {
        this.roomType = roomType;
        this.capacity = capacity;
        this.pricePerNight = pricePerNight;
        this.availabilityStatus = availabilityStatus;
    }

    
    public void setRoomId(int roomId) { 
        this.roomId = roomId; 
    }
    public int getRoomId() { 
        return roomId; 
    }

    public void setRoomType(String roomType) { 
        this.roomType = roomType; 
    }
    public String getRoomType() { 
        return roomType; 
    }

    public void setCapacity(int capacity) { 
        this.capacity = capacity; 
    }
    public int getCapacity() { 
        return capacity; 
    }

    public void setPricePerNight(float pricePerNight) { 
        this.pricePerNight = pricePerNight; 
    }
    public float getPricePerNight() { 
        return pricePerNight; 
    }

    public void setAvailabilityStatus(String availabilityStatus) { 
        this.availabilityStatus = availabilityStatus; 
    }
    public String getAvailabilityStatus() { 
        return availabilityStatus; 
    }
}
