package app.rentice.controller;

import java.util.List;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import app.rentice.model.Contract;
import app.rentice.service.ContractService;

@RestController
@RequestMapping("/contract")
@CrossOrigin(origins = "http://localhost:4200",allowCredentials = "true",maxAge = 3600)
public class ContractController
{
	@Autowired
	private ContractService contractService;
	
	@GetMapping("/findAllContract")
	public ResponseEntity<List<Contract>> findAllContract()
	{
		return new ResponseEntity<List<Contract>>(contractService.findAllContract(),HttpStatus.OK);
	}
	
	@GetMapping("/findContractById/{id}")
	public ResponseEntity<Contract> findContract(@PathVariable("id") Long idContract)
	{
		return new ResponseEntity<Contract>(contractService.findContractById(idContract),HttpStatus.OK);
	}
	
	@PostMapping("/saveContract")
	public ResponseEntity<Contract> saveContract(@RequestBody Contract contract)
	{
		return new ResponseEntity<Contract>(contractService.saveContract(contract),HttpStatus.OK);
	}
	
	@PutMapping("/updateContract")
	public ResponseEntity<Contract> updateContract(@RequestBody Contract contract)
	{
		return new ResponseEntity<Contract>(contractService.saveContract(contract),HttpStatus.OK);
	}
	
	@DeleteMapping("/deleteContract")
	public ResponseEntity<String> deleteContractById(@RequestParam("id") Long idContract)
	{
		return new ResponseEntity<String>(contractService.deleteContractById(idContract),HttpStatus.OK);
	}
	
	
	
}
