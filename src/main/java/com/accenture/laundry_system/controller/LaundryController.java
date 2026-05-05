package com.accenture.laundry_system.controller;

import com.accenture.laundry_system.model.Customer;
import com.accenture.laundry_system.service.LaundryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/laundry")
public class LaundryController {

    private final LaundryService laundryService;

    public LaundryController(LaundryService laundryService) {
        this.laundryService = laundryService;
    }

     @GetMapping("/customer/{id}")
     public Customer getCustomerById(Long id) {
         return laundryService.getCustomerById(id);
     }

     @GetMapping("/customers")
     public List<Customer> getAllCustomers() {
        return laundryService.getAllCustomers();
     }

     @PostMapping("/add")
     public Customer createCustomer(@RequestBody Customer customer) {
        return laundryService.createCustomer(customer);
     }

     @PutMapping("/update/{id}")
     public Customer updateCustomer(@PathVariable Long id, @RequestBody Customer updatedCustomer) {
        return laundryService.updateCustomer(id, updatedCustomer);
     }

     @DeleteMapping("/delete/{id}")
     public void deleteCustomer(@PathVariable Long id) {
        laundryService.deleteCustomer(id);
     }


}
