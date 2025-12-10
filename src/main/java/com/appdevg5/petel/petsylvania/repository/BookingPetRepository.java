package com.appdevg5.petel.petsylvania.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.appdevg5.petel.petsylvania.entity.BookingPetEntity;
import java.util.List;

@Repository
public interface BookingPetRepository extends JpaRepository<BookingPetEntity, Integer> {
    List<BookingPetEntity> findAllById(Iterable<Integer> ids);
}