package com.tnsif.customerserivce.repository;
import com.tnsif.customerserivce.entity.Customer;


import org.springframework.data.jpa.repository.JpaRepository;


public interface CustomerRepository extends JpaRepository<Customer, Integer>{

}