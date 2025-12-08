package com.appdevg5.petel.petsylvania.service;

import com.appdevg5.petel.petsylvania.entity.PetEntity;
import com.appdevg5.petel.petsylvania.repository.PetRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetService {

    @Autowired
    private PetRepository prepo;

    public PetService() {
        super();
    }

    //Create of CRUD
    public PetEntity postPetRecord(PetEntity pet) {
        return prepo.save(pet);
    }

    //Read all of CRUD
    public List<PetEntity> getAllPets() {
        return prepo.findAll();
    }

    //Read by ID
    public PetEntity getPetById(int id) {
        return prepo.findById(id).orElse(null);
    }

    //Update of CRUD
    public PetEntity updatePet(int id, PetEntity petDetails) {
        PetEntity pet = prepo.findById(id).orElseThrow(() ->
                new RuntimeException("Pet not found with id: " + id));

        pet.setType(petDetails.getType());
        pet.setBreed(petDetails.getBreed());
        pet.setAge(petDetails.getAge());
        pet.setSpecialNotes(petDetails.getSpecialNotes());

        return prepo.save(pet);
    }

    //Delete of CRUD
    public void deletePet(int id) {
        prepo.deleteById(id);
    }
}
