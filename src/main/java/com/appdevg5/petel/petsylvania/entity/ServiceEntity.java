package com.appdevg5.petel.petsylvania.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "service_entity")
public class ServiceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int serviceId;

    // FIX 3: These names MUST match your MySQL columns (title, icon)
    private String title;  
    private float price;
    private String icon;   

    public ServiceEntity() {
        super();
    }

    public ServiceEntity(String title, float price, String icon) {
        this.title = title;
        this.price = price;
        this.icon = icon;
    }

    // Getters and Setters
    public int getServiceId() { return serviceId; }
    public void setServiceId(int serviceId) { this.serviceId = serviceId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public float getPrice() { return price; }
    public void setPrice(float price) { this.price = price; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }
    
    // Helper: If frontend asks for 'serviceName', give it 'title' to be safe
    public String getServiceName() { return title; }
}