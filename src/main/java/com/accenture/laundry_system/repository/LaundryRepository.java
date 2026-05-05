package com.accenture.laundry_system.repository;

import com.accenture.laundry_system.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LaundryRepository extends JpaRepository<Customer, Long>{
}
