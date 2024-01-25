package app.rentice.service;

import java.util.List;

import app.rentice.model.Customer;


public interface CustomerService {

	public String saveCustomer(Customer customer);
	
	public String updateCustomer(Customer customer);
	
	public String deleteCustomer(Long id);
	
	public List<Customer> findAllCustomer();
	
}