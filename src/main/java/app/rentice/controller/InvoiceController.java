package app.rentice.controller;

import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import app.rentice.dto.InvoiceDto;
import app.rentice.service.CsvExportService;
import app.rentice.service.InvoiceExportToExcelService;
import app.rentice.service.InvoiceReportService;
import app.rentice.utils.ExcelGenerator;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import app.rentice.model.Invoice;
import app.rentice.service.InvoiceService;


@RestController
@RequestMapping("/api/invoice")
@CrossOrigin(origins = "http://localhost:4200",allowCredentials = "true",maxAge = 3600)
public class InvoiceController {

	@Autowired
	private InvoiceService invoiceService;
	@Autowired
	private InvoiceReportService invoiceReportService;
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

	@GetMapping("/findInvoicesByidContract/{id}")
	public ResponseEntity<List<Invoice>> findInvoicesByidContract(@PathVariable("id") Long idContract)
	{
		return new ResponseEntity<List<Invoice>>(invoiceService.findInvoicesByidContract(idContract), HttpStatus.OK);
	}
	@GetMapping("/searchInvoices/{keyword}")
	public ResponseEntity<List<Invoice>> searchInvoice(@PathVariable("keyword") String keyword)
	{
		return new ResponseEntity<List<Invoice>>(invoiceService.searchInvoices(keyword), HttpStatus.OK);
	}
	@GetMapping("/pdf/all")
	public void exportToPdf(HttpServletResponse response) throws IOException {
		this.invoiceReportService.exportToPdf(response);
	}

	@GetMapping("/excel/all")
	public void exportToExcel(HttpServletResponse response) throws IOException {
		this.invoiceReportService.exportToExcel(response);
	}
	@RequestMapping(path = "/csv/all")
	public void getAllEmployeesInCsv(HttpServletResponse servletResponse) throws IOException {
		servletResponse.setContentType("text/csv");
		servletResponse.addHeader("Content-Disposition","attachment; filename=\"invoices.csv\"");
		csvExportService.writeEmployeesToCsv(servletResponse.getWriter());
	}



}