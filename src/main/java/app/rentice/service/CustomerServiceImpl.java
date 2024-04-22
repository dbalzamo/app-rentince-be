package app.rentice.service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import app.rentice.model.Invoice;
import app.rentice.payload.response.InvoiceInfoResponse;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import app.rentice.model.Customer;
import app.rentice.repository.RepoCustomer;


@Service
public class CustomerServiceImpl implements CustomerService
{
	@Autowired
	private RepoCustomer repoCustomer;

	@Autowired
	private CustomerExportToCsvService customerExportToCsvService;

	@Autowired
	private CustomerExportToPdfService customerExportToPdfService;

	@Autowired
	private CustomerExportToExcelService customerExportToExcelService;



	@Override
	public Customer saveCustomer(Customer customer) {
		return repoCustomer.save(customer);
	}

	@Override
	public Customer updateCustomer(Customer customer) {
		return repoCustomer.save(customer);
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

	@Override
	public Optional<Customer> findById(Long id) {
		return repoCustomer.findById(id);
	}

	@Override
	public Long countCustomers() {
		return repoCustomer.count();
	}

	@Override
	public List<Customer> searchCustomers(String keyword) {
		return repoCustomer.searchCustomers("%"+keyword+"%");
	}




}