package app.rentice.controller;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import app.rentice.dto.InvoiceDto;
import app.rentice.model.Contract;
import app.rentice.model.Customer;
import app.rentice.repository.ContractRepository;
import app.rentice.service.*;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import app.rentice.model.Invoice;

import javax.swing.text.html.Option;


@RestController
@RequestMapping("/api/invoice")
@CrossOrigin(origins = "http://localhost:4200",allowCredentials = "true",maxAge = 3600)
public class InvoiceController {

	@Autowired
	private InvoiceService invoiceService;
	@Autowired
	private InvoiceExportToExcelService invoiceExportToExcelService;
	@Autowired
	private InvoiceExportToPdfService invoiceExportToPdfService;
	@Autowired
	private ContractService contractService;
	@Autowired
	private CustomerService customerService;

	@Autowired
	private CsvExportService csvExportService;
	@PostMapping("/saveInvoice")
	public ResponseEntity<Invoice> saveInvoice(@RequestBody InvoiceDto invoiceDto)
	{
		return new ResponseEntity<Invoice>(invoiceService.saveInvoice(invoiceDto), HttpStatus.OK);
	}
	
	
	@PutMapping("/updateInvoice")
	public ResponseEntity<Invoice> updateInvoice(@RequestBody Invoice invoice)
	{
		return new ResponseEntity<Invoice>(invoiceService.updateInvoice(invoice), HttpStatus.OK);
	}
	
	
	@GetMapping("/findAllInvoices")
	public ResponseEntity<List<Invoice>> findAllInvoices(){
		return new ResponseEntity<List<Invoice>>(invoiceService.findAllInvoice(), HttpStatus.OK);
	}
	
	
	@DeleteMapping("/deleteInvoice/{id}")
	public ResponseEntity<String> deleteInvoiceById(@PathVariable("id") Long id)
	{
		return new ResponseEntity<String>(invoiceService.deleteInvoiceById(id), HttpStatus.OK);
	}
	
	@GetMapping("/findInvoiceById/{id}")
	public ResponseEntity<Optional<Invoice>> findById(@PathVariable("id") Long id)
	{
		return new ResponseEntity<Optional<Invoice>>(invoiceService.findById(id), HttpStatus.OK);
	}

	@GetMapping("/getInvoices/Pagination/{page}/{size}")
	public ResponseEntity<Page<Invoice>> getInvoicesWithPaginationAndSorting(@PathVariable("page") int page, @PathVariable("size") int size )
	{
		return new ResponseEntity<Page<Invoice>>(invoiceService.getInvoicesWithPaginationAndSorting(page, size), HttpStatus.OK);
	}

	@GetMapping("/countInvoices")
	public ResponseEntity<Long> countInvoices()
	{
		return new ResponseEntity<Long>(invoiceService.countInvoices(), HttpStatus.OK);
	}

	@GetMapping("/sales")
	public ResponseEntity<Long> getSales()
	{
		return new ResponseEntity<Long>(invoiceService.getSales(), HttpStatus.OK);

	}
	/*
	@GetMapping("/salesByYear/{year}")
	public ResponseEntity<Long> getSalesByYear(@PathVariable("year") String year)
	{
		return new ResponseEntity<Long>(invoiceService.getSalesByYear(year), HttpStatus.OK);
	}
	*/
	@GetMapping("/salesByYear/{years}")
	public ResponseEntity<List<Long>> getSalesByYear(@PathVariable("years") String[] years)
	{
		return new ResponseEntity<List<Long>>(invoiceService.getSalesByYear(years), HttpStatus.OK);
	}

	@GetMapping("/findInvoicesByidContract/{id}")
	public ResponseEntity<List<Invoice>> findInvoicesByidContract(@PathVariable("id") Long idContract)
	{
		return new ResponseEntity<List<Invoice>>(invoiceService.findInvoicesByidContract(idContract), HttpStatus.OK);
	}
	@GetMapping("/searchInvoices/{idContract}/{idCustomer}/{keyword}")
	public ResponseEntity<List<Invoice>> searchInvoice(@PathVariable("keyword") String keyword,@PathVariable("idContract") Long idContract,@PathVariable("idCustomer") Long idCustomer)
	{
		return new ResponseEntity<List<Invoice>>(invoiceService.searchInvoices(keyword,idContract,idCustomer), HttpStatus.OK);
	}

	@GetMapping("/pdf/{idContract}/{idCustomer}")
	public void exportToPdfByContract(HttpServletResponse response, @PathVariable("idContract") Long idContract, @PathVariable("idCustomer") Long idCustomer) throws IOException {
		List<Invoice> invoices = invoiceService.findInvoicesByContractAndCustomer(idContract,idCustomer);

		Optional<Customer> customer = customerService.findById(idCustomer);
		Contract contract = contractService.findByIdContract(idContract);

		if(customer.isPresent()) {
			this.invoiceExportToPdfService.exportToPDFByContract(response, invoices, customer.get().getNomeEnte(), contract.getRifContratto());
		}
	}
	@GetMapping("/pdf/{idContract}/{idCustomer}/{search}")
	public void exportToPdfBySearch(HttpServletResponse response, @PathVariable("idContract") Long idContract, @PathVariable("idCustomer") Long idCustomer, @PathVariable("search") String search) throws IOException {
		List<Invoice> invoices = invoiceService.searchInvoices(search ,idContract, idCustomer);

		Optional<Customer> customer = customerService.findById(idCustomer);
		Contract contract = contractService.findByIdContract(idContract);

		if(customer.isPresent()) {
			this.invoiceExportToPdfService.exportToPDFByContract(response, invoices, customer.get().getNomeEnte(), contract.getRifContratto());
		}
	}

	@GetMapping("/excel/{idContract}/{idCustomer}/{search}")
	public void exportToExcelBySearch(HttpServletResponse response, @PathVariable("idContract") Long idContract, @PathVariable("idCustomer") Long idCustomer, @PathVariable("search") String search) throws IOException {

		List<Invoice> invoices = invoiceService.searchInvoices(search,idContract,idCustomer);

		Optional<Customer> customer = customerService.findById(idCustomer);
		Contract contract = contractService.findByIdContract(idContract);

		if(customer.isPresent()) {
			this.invoiceExportToExcelService.exportToExcelByContract(response, invoices, customer.get().getNomeEnte(), contract.getRifContratto());
		}

	}
	@GetMapping("/excel/{idContract}/{idCustomer}")
	public void exportToExcelByContract(HttpServletResponse response, @PathVariable("idContract") Long idContract, @PathVariable("idCustomer") Long idCustomer) throws IOException {

		List<Invoice> invoices = invoiceService.findInvoicesByContractAndCustomer(idContract,idCustomer);

		Optional<Customer> customer = customerService.findById(idCustomer);
		Contract contract = contractService.findByIdContract(idContract);

		if(customer.isPresent()) {
			this.invoiceExportToExcelService.exportToExcelByContract(response, invoices, customer.get().getNomeEnte(), contract.getRifContratto());
		}

	}
	@GetMapping(path = "/csv/{idContract}/{idCustomer}/{search}")
	public void exportToCsvBySearch(HttpServletResponse servletResponse, @PathVariable("idContract") Long idContract, @PathVariable("idCustomer") Long idCustomer, @PathVariable("search") String search) throws IOException {
		servletResponse.setContentType("text/csv");
		servletResponse.addHeader("Content-Disposition","attachment; filename=\"invoices.csv\"");
		List<Invoice> invoices = invoiceService.searchInvoices(search,idContract,idCustomer);
		csvExportService.writeInvoicesToCsvByContracts(servletResponse.getWriter(),invoices);
	}

	@GetMapping(path = "/csv/{idContract}/{idCustomer}")
	public void exportToCsvByContract(HttpServletResponse servletResponse, @PathVariable("idContract") Long idContract,@PathVariable("idCustomer") Long idCustomer) throws IOException {
		servletResponse.setContentType("text/csv");
		servletResponse.addHeader("Content-Disposition","attachment; filename=\"invoices.csv\"");
		List<Invoice> invoices = invoiceService.findInvoicesByContractAndCustomer(idContract,idCustomer);
		csvExportService.writeInvoicesToCsvByContracts(servletResponse.getWriter(), invoices);
	}



}