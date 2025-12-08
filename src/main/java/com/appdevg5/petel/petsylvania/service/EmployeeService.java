package com.appdevg5.petel.petsylvania.service;

import com.appdevg5.petel.petsylvania.entity.EmployeeEntity;
import com.appdevg5.petel.petsylvania.repository.EmployeeRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository erepo;

    public EmployeeService() {
        super();
    }

    //Create of CRUD
    public EmployeeEntity postEmployeeRecord(EmployeeEntity employee) {
        return erepo.save(employee);
    }

    //Read all of CRUD
    public List<EmployeeEntity> getAllEmployees() {
        return erepo.findAll();
    }

    //Read by ID
    public EmployeeEntity getEmployeeById(int id) {
        return erepo.findById(id).orElse(null);
    }

    //Update of CRUD
    public EmployeeEntity updateEmployee(int id, EmployeeEntity employeeDetails) {
        EmployeeEntity employee = erepo.findById(id).orElseThrow(() ->
                new RuntimeException("Employee not found with id: " + id));

        employee.setFirstName(employeeDetails.getFirstName());
        employee.setLastName(employeeDetails.getLastName());
        employee.setPosition(employeeDetails.getPosition());
        employee.setContactNumber(employeeDetails.getContactNumber());
        employee.setEmail(employeeDetails.getEmail());

        return erepo.save(employee);
    }

    //Delete of CRUD
    public void deleteEmployee(int id) {
        erepo.deleteById(id);
    }
}
