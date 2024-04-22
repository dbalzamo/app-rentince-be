package app.rentice.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import app.rentice.service.CustomerExportToCsvService;
import app.rentice.service.CustomerExportToExcelService;
import app.rentice.service.CustomerExportToPdfService;
import jakarta.servlet.http.HttpServletResponse;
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

import javax.swing.text.html.Option;

@RestController
@RequestMapping("/api/customer")
@CrossOrigin(origins = "http://localhost:4200",allowCredentials = "true",maxAge = 3600)

public class CustomerController
{
	@Autowired
	private CustomerService customerService;

	@Autowired
	private CustomerExportToExcelService customerExportToExcelService;

	@Autowired
	private CustomerExportToPdfService customerExportToPdfService;

	@Autowired
	private CustomerExportToCsvService customerExportToCsvService;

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
	@GetMapping("/pdf/{search}")
	public void exportToPdfBySearch(HttpServletResponse response, @PathVariable("search") String search) throws IOException {

		List<Customer> customers = customerService.searchCustomers(search);
		this.customerExportToPdfService.exportToPDF(response, customers);
	}

	@GetMapping("/excel/{search}")
	public void exportToExcelBySearch(HttpServletResponse response, @PathVariable("search") String search) throws IOException {

		List<Customer> customers = customerService.searchCustomers(search);
		this.customerExportToExcelService.exportToExcel(response, customers);

	}
	@GetMapping(path = "/csv/{search}")
	public void exportToCsvBySearch(HttpServletResponse servletResponse, @PathVariable("search") String search) throws IOException {
		servletResponse.setContentType("text/csv");
		servletResponse.addHeader("Content-Disposition","attachment; filename=\"customers.csv\"");
		List<Customer> customers = customerService.searchCustomers(search);
		customerExportToCsvService.writeCustomersToCsv(servletResponse.getWriter(), customers);
	}
	@GetMapping("/pdf/all")
	public void exportToPdfAll(HttpServletResponse response) throws IOException {

		List<Customer> customers = customerService.findAllCustomer();
		this.customerExportToPdfService.exportToPDF(response, customers);
	}

	@GetMapping("/excel/all")
	public void exportToExcelAll(HttpServletResponse response) throws IOException {

		List<Customer> customers = customerService.findAllCustomer();
		this.customerExportToExcelService.exportToExcel(response, customers);

	}
	@GetMapping(path = "/csv/all")
	public void exportToCsvAll(HttpServletResponse servletResponse) throws IOException {
		servletResponse.setContentType("text/csv");
		servletResponse.addHeader("Content-Disposition","attachment; filename=\"customers.csv\"");
		List<Customer> customers = customerService.findAllCustomer();
		customerExportToCsvService.writeCustomersToCsv(servletResponse.getWriter(), customers);
	}

}