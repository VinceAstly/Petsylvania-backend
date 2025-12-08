package com.appdevg5.petel.petsylvania.service;

import com.appdevg5.petel.petsylvania.entity.CustomerEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.appdevg5.petel.petsylvania.repository.CustomerRepository;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository crepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public CustomerService() {
        super();
    }

    //Create of CRUD
    public CustomerEntity postCustomerRecord(CustomerEntity customer) {
        String hashedPassword = passwordEncoder.encode(customer.getPassword());
        customer.setPassword(hashedPassword);
        
        return crepo.save(customer);
    }

    //Read all of CRUD
    public List<CustomerEntity> getAllCustomer() {
        return crepo.findAll();
    }

    //Read by ID
    public CustomerEntity getCustomerById(int id) {
        return crepo.findById(id).orElse(null);
    }

    //Update of CRUD
    public CustomerEntity updateCustomer(int id, CustomerEntity customerDetails) {
        CustomerEntity customer = crepo.findById(id).orElseThrow(() ->
                new RuntimeException("Customer not found with id: " + id));
        customer.setFirstName(customerDetails.getFirstName());
        customer.setLastName(customerDetails.getLastName());
        customer.setContactNumber(customerDetails.getContactNumber());
        customer.setEmail(customerDetails.getEmail());
        customer.setAddress(customerDetails.getAddress());
        if (customerDetails.getPassword() != null && !customerDetails.getPassword().isEmpty()) {
        customer.setPassword(passwordEncoder.encode(customerDetails.getPassword()));
        }
        return crepo.save(customer);
    }

    //Delete of CRUD
    public void deleteCustomer(int id) {
        crepo.deleteById(id);
    }
}
