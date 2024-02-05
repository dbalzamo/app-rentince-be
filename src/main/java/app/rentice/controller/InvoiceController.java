package app.rentice.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import app.rentice.model.Invoice;
import app.rentice.service.InvoiceService;


@RestController
@RequestMapping("/api/invoice")
@CrossOrigin(origins = "http://localhost:4200",allowCredentials = "true",maxAge = 3600)
public class InvoiceController {

	@Autowired
	private InvoiceService invoiceService;
	
	
	@PostMapping("/saveInvoice")
	public ResponseEntity<Invoice> saveInvoice(@RequestBody Invoice invoice)
	{
		return new ResponseEntity<Invoice>(invoiceService.saveInvoice(invoice), HttpStatus.OK);
	}
	
	
	@PutMapping("/updateInvoice")
	public ResponseEntity<Invoice> updateInvoice(@RequestBody Invoice invoice)
	{
		return new ResponseEntity<Invoice>(invoiceService.updateInvoice(invoice), HttpStatus.OK);
	}
	
	
	@GetMapping("/getInvoices")
	public ResponseEntity<List<Invoice>> findAllInvoices(){
		return new ResponseEntity<List<Invoice>>(invoiceService.findAllInvoice(), HttpStatus.OK);
	}
	
	
	@DeleteMapping("/deleteInvoice")
	public ResponseEntity<String> deleteInvoiceById(@RequestParam("id") Long id)
	{
		return new ResponseEntity<String>(invoiceService.deleteInvoiceById(id), HttpStatus.OK);
	}
	
	@GetMapping("/findById")
	public ResponseEntity<Optional<Invoice>> findById(@RequestParam("id") Long id)
	{
		return new ResponseEntity<Optional<Invoice>>(invoiceService.findById(id), HttpStatus.OK);
	}
	
	@GetMapping("/getInvoices/orderByIssueDate")
	public ResponseEntity<List<Invoice>> orderInvoicesByIssueDate(){
		return new ResponseEntity<List<Invoice>>(invoiceService.findAllOrderedByIssueDate(), HttpStatus.OK);
	}
}