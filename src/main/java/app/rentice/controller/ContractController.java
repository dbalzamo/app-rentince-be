package app.rentice.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import app.rentice.dto.ContractDto;
import app.rentice.model.Customer;
import app.rentice.service.*;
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

import app.rentice.model.Contract;

@RestController
@RequestMapping("/api/contract")
@CrossOrigin(origins = "http://localhost:4200",allowCredentials = "true",maxAge = 3600)
public class ContractController
{
	@Autowired
	private ContractService contractService;
	@Autowired
	private CustomerService customerService;

	@Autowired
	private ContractExportToCsvService csvExportService;

	@Autowired
	private ContractExportToPdfService contractExportToPdfService;
	@Autowired
	private ContractExportToExcelService contractExportToExcelService;


	@GetMapping("/findAllContracts")
	public ResponseEntity<List<Contract>> findAllContract()
	{
		return new ResponseEntity<List<Contract>>(contractService.findAllContract(),HttpStatus.OK);
	}
	
	@GetMapping("/findContractById/{id}")
	public ResponseEntity<Contract> findContract(@PathVariable("id") Long idContract)
	{
		return new ResponseEntity<Contract>(contractService.findByIdContract(idContract),HttpStatus.OK);
	}

	@PostMapping("/saveContract")
	public ResponseEntity<ContractDto> saveContract(@RequestBody ContractDto contractDto)
	{
		return new ResponseEntity<ContractDto>(contractService.saveContract(contractDto),HttpStatus.OK);
	}
/*	@PostMapping("/saveContract")
	public ResponseEntity<Contract> saveContract(@RequestBody Contract contract)
	{
		return new ResponseEntity<Contract>(contractService.saveContract(contract), HttpStatus.OK);
	}
	*/
	@PutMapping("/updateContract")
	public ResponseEntity<ContractDto> updateContract(@RequestBody ContractDto contractDto)
	{
		return new ResponseEntity<ContractDto>(contractService.saveContract(contractDto),HttpStatus.OK);
	}
	
	@DeleteMapping("/deleteContract/{id}")
	public ResponseEntity<String> deleteContractById(@PathVariable("id") Long idContract)
	{
		return new ResponseEntity<String>(contractService.deleteContractById(idContract),HttpStatus.OK);
	}
	@GetMapping("/countContracts")
	public ResponseEntity<Long> countContracts(){
		return new ResponseEntity<Long>(contractService.countContract(), HttpStatus.OK);
	}

	@GetMapping("/findContractByidCustomer/{id}")
	public ResponseEntity<List<Contract>> findContractByidCustomer(@PathVariable("id") Long idCustomer){
		return new ResponseEntity<List<Contract>>(contractService.findContractByidCustomer(idCustomer), HttpStatus.OK);
	}
	@GetMapping("/searchContracts/{idCustomer}/{codice}")
	public ResponseEntity<List<Contract>> searchContractsByCustomer(@PathVariable("codice") String codice, @PathVariable("idCustomer") Long idCustomer ){

		return new ResponseEntity<List<Contract>>(contractService.searchContractsByCustomer(codice, idCustomer), HttpStatus.OK);
	}
	@GetMapping("/pdf/{idCustomer}/{search}")
	public void exportToPdfBySearch(HttpServletResponse response, @PathVariable("idCustomer") Long idCustomer, @PathVariable("search") String search) throws IOException {

		List<Contract> contracts = contractService.searchContractsByCustomer(search ,idCustomer);
		this.contractExportToPdfService.exportToPDFByCustomer(response, contracts, contracts.get(0).getCustomer().getNomeEnte());
	}
	@GetMapping("/pdf/{idCustomer}")
	public void exportToPdfByCustomer(HttpServletResponse response, @PathVariable("idCustomer") Long idCustomer) throws IOException {

		List<Contract> contracts = contractService.findContractByidCustomer(idCustomer);
		Optional<Customer> customer = customerService.findById(idCustomer);
		String customerName = "";
		if(customer.isPresent()){
			customerName = customer.get().getNomeEnte();
		}
		this.contractExportToPdfService.exportToPDFByCustomer(response, contracts,customerName);
	}

	@GetMapping("/excel/{idCustomer}/{search}")
	public void exportToExcelBySearch(HttpServletResponse response, @PathVariable("idCustomer") Long idCustomer, @PathVariable(value = "search") String search) throws IOException {

		List<Contract> contracts = contractService.searchContractsByCustomer(search ,idCustomer);
		Optional<Customer> customer = customerService.findById(idCustomer);
		String customerName = "";
		if(customer.isPresent()){
			customerName = customer.get().getNomeEnte();
		}
		this.contractExportToExcelService.exportToExcelByCustomer(response, contracts,customerName);

	}
	@GetMapping("/excel/{idCustomer}")
	public void exportToExcelByCustomer(HttpServletResponse response, @PathVariable("idCustomer") Long idCustomer) throws IOException {

		List<Contract> contracts = contractService.findContractByidCustomer(idCustomer);
		Optional<Customer> customer = customerService.findById(idCustomer);
		String customerName = "";
		if(customer.isPresent()){
			customerName = customer.get().getNomeEnte();
		}
		this.contractExportToExcelService.exportToExcelByCustomer(response, contracts,customerName);

	}
	@GetMapping(path = "/csv/{idCustomer}/{search}")
	public void exportToCsvBySearch(HttpServletResponse servletResponse, @PathVariable("idCustomer") Long idCustomer, @PathVariable(value = "search") String search) throws IOException {
		servletResponse.setContentType("text/csv");
		servletResponse.addHeader("Content-Disposition","attachment; filename=\"contracts.csv\"");
		List<Contract> contracts = contractService.searchContractsByCustomer(search,idCustomer);
		csvExportService.writeContractsToCsvByCustomer(servletResponse.getWriter(), contracts, idCustomer);
	}
	@GetMapping(path = "/csv/{idCustomer}")
	public void exportToCsvByCustomer(HttpServletResponse servletResponse, @PathVariable("idCustomer") Long idCustomer) throws IOException {
		servletResponse.setContentType("text/csv");
		servletResponse.addHeader("Content-Disposition","attachment; filename=\"contracts.csv\"");
		List<Contract> contracts = contractService.findContractByidCustomer(idCustomer);
		csvExportService.writeContractsToCsvByCustomer(servletResponse.getWriter(), contracts, idCustomer);
	}
}