package com.appdevg5.petel.petsylvania.service;

import com.appdevg5.petel.petsylvania.entity.ServiceEntity;
import com.appdevg5.petel.petsylvania.repository.ServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ServiceService {

    @Autowired
    private ServiceRepository srepo;

    // Create
    public ServiceEntity postServiceRecord(ServiceEntity service) {
        return srepo.save(service);
    }

    // Read All
    public List<ServiceEntity> getAllServices() {
        return srepo.findAll();
    }

    // Read by ID
    public ServiceEntity getServiceById(int id) {
        return srepo.findById(id).orElse(null);
    }

    // Update
    public ServiceEntity updateService(int id, ServiceEntity serviceDetails) {
        ServiceEntity service = srepo.findById(id).orElseThrow(() ->
                new RuntimeException("Service not found with id: " + id));

        service.setTitle(serviceDetails.getTitle());
        service.setPrice(serviceDetails.getPrice());
        service.setIcon(serviceDetails.getIcon());

        return srepo.save(service);
    }

    // Delete
    public void deleteService(int id) {
        srepo.deleteById(id);
    }
}   