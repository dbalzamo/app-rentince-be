package app.rentice.service;

import java.util.List;
import java.util.Optional;

import app.rentice.model.Customer;
import app.rentice.model.Invoice;
import app.rentice.payload.response.InvoiceInfoResponse;


public interface CustomerService
{
	public Customer saveCustomer(Customer customer);
	
	public Customer updateCustomer(Customer customer);
	
	public String deleteCustomer(Long id);
	
	public List<Customer> findAllCustomer();
	
	public Optional<Customer> findById(Long id); 

	public Long countCustomers();

}