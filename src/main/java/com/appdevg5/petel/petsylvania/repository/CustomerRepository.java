package com.appdevg5.petel.petsylvania.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.appdevg5.petel.petsylvania.entity.CustomerEntity;

@Repository
public interface CustomerRepository extends JpaRepository<CustomerEntity, Integer> {
    CustomerEntity findByCustomerId(int customerId);
    
    CustomerEntity findByEmail(String email); 
}