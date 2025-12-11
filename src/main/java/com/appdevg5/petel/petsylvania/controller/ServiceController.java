package com.appdevg5.petel.petsylvania.controller;

import com.appdevg5.petel.petsylvania.entity.ServiceEntity;
import com.appdevg5.petel.petsylvania.service.ServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/services") 
@CrossOrigin(origins = "http://localhost:3000") 
public class ServiceController {

    @Autowired
    private ServiceService sserv;

    @GetMapping
    public List<ServiceEntity> getAllServices() {
        return sserv.getAllServices();
    }

    // Create
    @PostMapping("/postservicerecord")
    public ServiceEntity postServiceRecord(@RequestBody ServiceEntity service) {
        return sserv.postServiceRecord(service);
    }
}