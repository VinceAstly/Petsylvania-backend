package com.appdevg5.petel.petsylvania.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class EmployeeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int employeeId;

    private String firstName;
    private String lastName;
    private String position;
    private String contactNumber;
    private String email;

    public EmployeeEntity() { 
        super(); 
    }

    public EmployeeEntity(String firstName, String lastName, String position, String contactNumber, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.position = position;
        this.contactNumber = contactNumber;
        this.email = email;
    }

    
    public void setEmployeeId(int employeeId) { 
        this.employeeId = employeeId; 
    }
    public int getEmployeeId() { 
        return employeeId; 
    }

    public void setFirstName(String firstName) { 
        this.firstName = firstName; 
    }
    public String getFirstName() { 
        return firstName; 
    }

    public void setLastName(String lastName) { 
        this.lastName = lastName; 
    }
    public String getLastName() { 
        return lastName; 
    }

    
    public void setPosition(String position) { 
        this.position = position; 
    }
    public String getPosition() { 
        return position; 
    }

    
    public void setContactNumber(String contactNumber) { 
        this.contactNumber = contactNumber; 
    }
    public String getContactNumber() { 
        return contactNumber; 
    }

    public void setEmail(String email) { 
        this.email = email; 
    }
    public String getEmail() { 
        return email; 
    }
}
