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

    public ServiceService() {
        super();
    }

    //Create of CRUD
    public ServiceEntity postServiceRecord(ServiceEntity service) {
        return srepo.save(service);
    }

    //Read all of CRUD
    public List<ServiceEntity> getAllServices() {
        return srepo.findAll();
    }

    //Read by ID
    public ServiceEntity getServiceById(int id) {
        return srepo.findById(id).orElse(null);
    }

    //Update of CRUD
    public ServiceEntity updateService(int id, ServiceEntity serviceDetails) {
        ServiceEntity service = srepo.findById(id).orElseThrow(() ->
                new RuntimeException("Service not found with id: " + id));

        service.setServiceName(serviceDetails.getServiceName());
        service.setDescription(serviceDetails.getDescription());
        service.setPrice(serviceDetails.getPrice());

        return srepo.save(service);
    }

    //Delete of CRUD
    public void deleteService(int id) {
        srepo.deleteById(id);
    }
}