package app.rentice.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import app.rentice.model.Customer;
import app.rentice.service.CustomerService;

@RestController
@RequestMapping("/api/customer")
@CrossOrigin(origins = "http://localhost:4200",allowCredentials = "true",maxAge = 3600)

public class CustomerController
{
	@Autowired
	private CustomerService customerService;


	@PostMapping("/saveCustomer")
	public ResponseEntity<Customer> saveCustomer(@RequestBody Customer customer)
	{
		return new ResponseEntity<Customer>(customerService.saveCustomer(customer), HttpStatus.OK);
	}
	
	
	@PutMapping("/updateCustomer")
	public ResponseEntity<Customer> updateCustomer(@RequestBody Customer customer)
	{
		return new ResponseEntity<Customer>(customerService.saveCustomer(customer), HttpStatus.OK);
	}
	
	
	@GetMapping("/findAllCustomers")
	public List<Customer> findAllCustomers()
	{
		return customerService.findAllCustomer();
	}
	
	
	@DeleteMapping("/deleteCustomer/{id}")
	public ResponseEntity<String> deleteCustomer(@PathVariable("id") Long id)
	{
		return new ResponseEntity<String>(customerService.deleteCustomer(id), HttpStatus.OK);
	}
	
	
	@GetMapping("/findCustomerById/{id}")
	public ResponseEntity<Optional<Customer>> findById(@PathVariable("id") Long id)
	{
		return new ResponseEntity<Optional<Customer>>(customerService.findById(id), HttpStatus.OK);
	}

	@GetMapping("/countCustomers")
	public ResponseEntity<Long> countCustomers()
	{
		return new ResponseEntity<Long>(customerService.countCustomers(), HttpStatus.OK);
	}
	@GetMapping("/searchCustomers/{keyword}")
	public ResponseEntity<List<Customer>> searchCustomers(@PathVariable String keyword)
	{
		return new ResponseEntity<List<Customer>>(customerService.searchCustomers(keyword), HttpStatus.OK);
	}

}