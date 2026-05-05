package com.accenture.laundry_system.service;

import com.accenture.laundry_system.model.Customer;
import com.accenture.laundry_system.repository.LaundryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LaundryService {

    private final LaundryRepository laundryRepository;

    public LaundryService(LaundryRepository laundryRepository) {
        this.laundryRepository = laundryRepository;
    }

    public Customer createCustomer(Customer customer) {
        return laundryRepository.save(customer);
    }

    public Customer updateCustomer(Long id, Customer updatedCustomer) {
        Customer existingCustomer = laundryRepository.findById(id).orElse(null);

        if (existingCustomer != null) {
            existingCustomer.setName(updatedCustomer.getName());
            existingCustomer.setAddress(updatedCustomer.getAddress());
            existingCustomer.setContact(updatedCustomer.getContact());
            laundryRepository.save(existingCustomer);
        }
        return existingCustomer;
    }

    public List<Customer> getAllCustomers() {
        return laundryRepository.findAll();
    }

    public Customer getCustomerById(Long id) {
        return laundryRepository.findById(id).orElse(null);
    }

    public void deleteCustomer(Long id) {
        laundryRepository.deleteById(id);
    }
}
