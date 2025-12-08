package com.appdevg5.petel.petsylvania.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ServiceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int serviceId;

    private String serviceName;
    private String description;
    private float price;

    public ServiceEntity() {
        super();
    }

    public ServiceEntity(String serviceName, String description, float price) {
        this.serviceName = serviceName;
        this.description = description;
        this.price = price;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }   
    public int getServiceId() {
        return serviceId;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }
    public String getServiceName() {
        return serviceName;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    public String getDescription() {
        return description;
    }

    public void setPrice(float price) {
        this.price = price;
    }
    public float getPrice() {
        return price;
    }
}