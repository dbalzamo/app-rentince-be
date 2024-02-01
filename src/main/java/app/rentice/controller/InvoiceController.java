package app.rentice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import app.rentice.model.Invoice;
import app.rentice.service.InvoiceService;


@RestController
@RequestMapping("/api/invoice")
@CrossOrigin(origins = "http://localhost:4200",allowCredentials = "true",maxAge = 3600)
public class InvoiceController {

	@Autowired
	private InvoiceService invoiceService;
	
	@GetMapping("/getInvoices")
	public ResponseEntity<List<Invoice>> findAllInvoices(){
		return new ResponseEntity<List<Invoice>>(invoiceService.findAllInvoice(), HttpStatus.OK);
	}
	
}