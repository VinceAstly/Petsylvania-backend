package com.appdevg5.petel.petsylvania.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;

@Entity
public class PetEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int petId;

    private String type;
    private String breed;
    private int age;
    private String specialNotes;

    @ManyToOne
    @JoinColumn(name = "customerId")
    private CustomerEntity customer;

    public PetEntity() { super(); }

    public PetEntity(String type, String breed, int age, String specialNotes, CustomerEntity customer) {
        this.type = type;
        this.breed = breed;
        this.age = age;
        this.specialNotes = specialNotes;
        this.customer = customer;
    }

    public void setPetId(int petId) { 
        this.petId = petId; 
    }
    public int getPetId() { 
        return petId; 
    }

    public void setType(String type) {
        this.type = type; 
    }
    public String getType() { 
        return type; 
    }

    
    public void setBreed(String breed) { 
        this.breed = breed; 
    }
    public String getBreed() { 
        return breed; 
    }

    
    public void setAge(int age) { 
        this.age = age; 
    }
    public int getAge() { 
        return age; 
    }

    
    public void setSpecialNotes(String specialNotes) { 
        this.specialNotes = specialNotes; 
    }
    public String getSpecialNotes() { 
        return specialNotes; 
    }

    
    public void setCustomer(CustomerEntity customer) { 
        this.customer = customer; 
    }
    public CustomerEntity getCustomer() { 
        return customer; 
    }
}
