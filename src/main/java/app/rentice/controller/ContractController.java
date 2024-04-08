package app.rentice.controller;

import java.util.List;

import app.rentice.dto.ContractDto;
import app.rentice.model.Customer;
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
import app.rentice.service.ContractService;

@RestController
@RequestMapping("/api/contract")
@CrossOrigin(origins = "http://localhost:4200",allowCredentials = "true",maxAge = 3600)
public class ContractController
{
	@Autowired
	private ContractService contractService;
	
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
	@GetMapping("/searchContracts/{codice}")
	public ResponseEntity<List<Contract>> searchContracts(@PathVariable("codice") String codice){
		return new ResponseEntity<List<Contract>>(contractService.searchContracts(codice), HttpStatus.OK);
	}
}