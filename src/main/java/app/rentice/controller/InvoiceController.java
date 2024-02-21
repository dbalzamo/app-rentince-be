package app.rentice.controller;

import java.util.List;
import java.util.Optional;

import app.rentice.dto.InvoiceDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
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

import app.rentice.model.Invoice;
import app.rentice.service.InvoiceService;


@RestController
@RequestMapping("/api/invoice")
@CrossOrigin(origins = "http://localhost:4200",allowCredentials = "true",maxAge = 3600)
public class InvoiceController {

	@Autowired
	private InvoiceService invoiceService;
	
	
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

	@GetMapping("/findInvoicesByidContract/{id}")
	public ResponseEntity<List<Invoice>> findInvoicesByidContract(@PathVariable("id") Long idContract)
	{
		return new ResponseEntity<List<Invoice>>(invoiceService.findInvoicesByidContract(idContract), HttpStatus.OK);
	}
}