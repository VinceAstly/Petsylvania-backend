package com.appdevg5.petel.petsylvania.controller;

import com.appdevg5.petel.petsylvania.entity.EmployeeEntity;
import com.appdevg5.petel.petsylvania.service.EmployeeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee")
@CrossOrigin(origins = "https://localhost:3000")
public class EmployeeController {

    @Autowired
    private EmployeeService eserv;

    @GetMapping("/print")
    public String print() {
        return "Hello, Employee";
    }

    //Create of CRUD
    @PostMapping("/postemployeerecord")
    public EmployeeEntity postEmployeeRecord(@RequestBody EmployeeEntity employee) {
        return eserv.postEmployeeRecord(employee);
    }

    //Read all of CRUD
    @GetMapping("/getAllEmployee")
    public List<EmployeeEntity> getAllEmployee() {
        return eserv.getAllEmployees();
    }

    //Read by ID
    @GetMapping("/{id}")
    public EmployeeEntity getEmployeeById(@PathVariable Integer id) {
        return eserv.getEmployeeById(id);
    }

    //Update of CRUD
    @PutMapping("/{id}")
    public EmployeeEntity updateEmployee(@PathVariable Integer id, @RequestBody EmployeeEntity employee) {
        return eserv.updateEmployee(id, employee);
    }

    //Delete of CRUD
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Integer id) {
        eserv.deleteEmployee(id);
        return "Employee with id " + id + " deleted successfully.";
    }
}
