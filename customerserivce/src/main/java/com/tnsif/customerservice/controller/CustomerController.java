package com.tnsif.customerservice.controller;

import java.util.List;
import java.util.NoSuchElementException;

import com.tnsif.customerservice.entity.Customer;
import com.tnsif.customerservice.service.CustomerService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
	
@RestController
public class CustomerController {
	@Autowired
	private CustomerService Service;
	
	@GetMapping("/")
	public String send() {
		return "Hello from Thirukumaran";
	}
	
	@GetMapping("/customerservice") 
	public List<Customer> listAll() {
		return Service.listAll();
	}
	@GetMapping("/customerservice/{id}")
	public ResponseEntity<Customer> get(@PathVariable Integer id) {
		try {
			Customer customer = Service.get(id);
			return new ResponseEntity<Customer>(customer, HttpStatus.OK);
		} catch (NoSuchElementException e) {
			return new ResponseEntity<Customer>(HttpStatus.NOT_FOUND);
		}

	}

	 @PostMapping("/customerservice")
	    public ResponseEntity<Customer> add(@RequestBody Customer customer) {
	        Service.save(customer);
	        return new ResponseEntity<>(HttpStatus.CREATED);
	    }

	@PutMapping("/customerservice/{id}") 
	public ResponseEntity<Customer> update(@RequestBody Customer customer, @PathVariable Integer id) {
		try {
			Customer cust = Service.get(id);
			cust.setName(customer.getName());
			cust.setCity(customer.getCity());
			cust.setEmail(customer.getEmail());
			cust.setAddress(customer.getAddress());
			cust.setOrderId(customer.getOrderId());
			cust.setPhone(customer.getPhone());
			Service.save(cust);
			return new ResponseEntity<Customer>(cust,HttpStatus.OK);
		} catch (NoSuchElementException e) {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}

	}
	@DeleteMapping("/customerservice/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        try {
            Service.delete(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.CREATED);
        }
    }
}

