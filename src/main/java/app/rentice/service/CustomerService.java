package app.rentice.service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import app.rentice.model.Customer;
import jakarta.servlet.http.HttpServletResponse;


public interface CustomerService
{
	public Customer saveCustomer(Customer customer);
	
	public Customer updateCustomer(Customer customer);
	
	public String deleteCustomer(Long id);
	
	public List<Customer> findAllCustomer();
	
	public Optional<Customer> findById(Long id); 

	public Long countCustomers();
    List<Customer> searchCustomers(String keyword);


}