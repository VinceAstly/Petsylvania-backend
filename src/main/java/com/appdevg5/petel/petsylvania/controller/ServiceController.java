package com.appdevg5.petel.petsylvania.controller;

import com.appdevg5.petel.petsylvania.entity.ServiceEntity;
import com.appdevg5.petel.petsylvania.service.ServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/service")
@CrossOrigin(origins = "http://localhost:3000") 
public class ServiceController {

    @Autowired
    private ServiceService sserv;

    @GetMapping("/print")
    public String print() {
        return "Hello, Service";
    }

    //Create of CRUD
    @PostMapping("/postservicerecord")
    public ServiceEntity postServiceRecord(@RequestBody ServiceEntity service) {
        return sserv.postServiceRecord(service);
    }

    //Read all of CRUD 
    @GetMapping("/getAllService")
    public List<ServiceEntity> getAllService() {
        return sserv.getAllServices();
    }

    //Read by ID
    @GetMapping("/{id}")
    public ServiceEntity getServiceById(@PathVariable Integer id) {
        return sserv.getServiceById(id);
    }

    //Update of CRUD
    @PutMapping("/{id}")
    public ServiceEntity updateService(@PathVariable Integer id, @RequestBody ServiceEntity service) {
        return sserv.updateService(id, service);
    }

    //Delete of CRUD
    @DeleteMapping("/{id}")
    public String deleteService(@PathVariable Integer id) {
        sserv.deleteService(id);
        return "Service with id " + id + " deleted successfully.";
    }
}