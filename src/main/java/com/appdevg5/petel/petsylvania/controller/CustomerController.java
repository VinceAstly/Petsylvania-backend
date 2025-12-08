package com.appdevg5.petel.petsylvania.controller;

import com.appdevg5.petel.petsylvania.entity.CustomerEntity;
import com.appdevg5.petel.petsylvania.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.appdevg5.petel.petsylvania.repository.CustomerRepository;
import com.appdevg5.petel.petsylvania.dto.LoginRequest;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin(origins = "http://localhost:3000") 
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private CustomerRepository customerRepository; 

    @Autowired
    private PasswordEncoder passwordEncoder;
   
    @PostMapping("/register")
    public ResponseEntity<?> registerCustomer(@RequestBody CustomerEntity customer) {
    if (customerRepository.findByEmail(customer.getEmail()) != null) {
        return new ResponseEntity<>("Registration failed: Email already exists.", HttpStatus.CONFLICT);
    }

    CustomerEntity savedCustomer = customerService.postCustomerRecord(customer);
    savedCustomer.setPassword(null); 
    return new ResponseEntity<>(savedCustomer, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginCustomer(@RequestBody LoginRequest loginRequest) {
        CustomerEntity customer = customerRepository.findByEmail(loginRequest.getEmail());
        
        if (customer == null) {
            return new ResponseEntity<>("Invalid Credentials: User not found.", HttpStatus.UNAUTHORIZED);
        }
        
        if (passwordEncoder.matches(loginRequest.getPassword(), customer.getPassword())) {
            customer.setPassword(null);
            return new ResponseEntity<>(customer, HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Invalid Credentials: Incorrect password.", HttpStatus.UNAUTHORIZED);
        }
    }
    
    //Read all of CRUD 
    @GetMapping
    public List<CustomerEntity> getAllCustomers() {
        return customerService.getAllCustomer();
    }

    //Read by ID
    @GetMapping("/{id}")
    public CustomerEntity getCustomerById(@PathVariable Integer id) {
        return customerService.getCustomerById(id);
    }

    //Update of CRUD 
    @PutMapping("/{id}")
    public CustomerEntity updateCustomer(@PathVariable Integer id, @RequestBody CustomerEntity customer) {
        return customerService.updateCustomer(id, customer);
    }

    //Delete of CRUD 
    @DeleteMapping("/{id}")
    public String deleteCustomer(@PathVariable Integer id) {
        customerService.deleteCustomer(id);
        return "Customer with id " + id + " deleted successfully.";
    }
}