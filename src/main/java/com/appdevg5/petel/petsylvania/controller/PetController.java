package com.appdevg5.petel.petsylvania.controller;

import com.appdevg5.petel.petsylvania.entity.PetEntity;
import com.appdevg5.petel.petsylvania.service.PetService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pet")
@CrossOrigin(origins = "https://localhost:3000")
public class PetController {

    @Autowired
    private PetService pserv;

    @GetMapping("/print")
    public String print() {
        return "Hello, Pet";
    }

    //Create of CRUD
    @PostMapping("/postpetrecord")
    public PetEntity postPetRecord(@RequestBody PetEntity pet) {
        return pserv.postPetRecord(pet);
    }

    //Read all of CRUD
    @GetMapping("/getAllPet")
    public List<PetEntity> getAllPet() {
        return pserv.getAllPets();
    }

    //Read by ID
    @GetMapping("/{id}")
    public PetEntity getPetById(@PathVariable Integer id) {
        return pserv.getPetById(id);
    }

    //Update of CRUD
    @PutMapping("/{id}")
    public PetEntity updatePet(@PathVariable Integer id, @RequestBody PetEntity pet) {
        return pserv.updatePet(id, pet);
    }

    //Delete of CRUD
    @DeleteMapping("/{id}")
    public String deletePet(@PathVariable Integer id) {
        pserv.deletePet(id);
        return "Pet with id " + id + " deleted successfully.";
    }
}
