package com.appdevg5.petel.petsylvania.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.appdevg5.petel.petsylvania.entity.PetEntity;

@Repository
public interface PetRepository extends JpaRepository<PetEntity, Integer> {
    PetEntity findByPetId(int petId);
}
