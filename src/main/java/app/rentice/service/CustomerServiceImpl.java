package app.rentice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import app.rentice.model.Customer;
import app.rentice.repository.RepoCustomer;


@Service
public class CustomerServiceImpl implements CustomerService{

	@Autowired
	private RepoCustomer repoCustomer;
	
	
	@Override
	public String saveCustomer(Customer customer) {
		repoCustomer.save(customer);
		return "Insert customer successfully.";
	}

	@Override
	public String updateCustomer(Customer customer) {
		repoCustomer.save(customer);
		return "Updated customer successfully.";
	}

	@Override
	public String deleteCustomer(Long id) {
		repoCustomer.deleteById(id);
		return "Deleted customer successfully.";
	}

	@Override
	public List<Customer> findAllCustomer() {
		return repoCustomer.findAll();
	}

	
}