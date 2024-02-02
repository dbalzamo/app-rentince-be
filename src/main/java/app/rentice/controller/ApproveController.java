package app.rentice.controller;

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

import app.rentice.model.Approve;
import app.rentice.service.ApproveService;

@RestController
@RequestMapping("/api/approve")
@CrossOrigin(origins = "http://localhost:4200",allowCredentials = "true",maxAge = 3600)
public class ApproveController 
{

	@Autowired
	private ApproveService approveService;
	
	
	@PostMapping("/saveApprove")
	public ResponseEntity<Approve> saveApprove(@RequestBody Approve approve)
	{
		return new ResponseEntity<Approve>(approveService.saveApprove(approve), HttpStatus.OK);
	}


	@PutMapping("updateApprove")
	public ResponseEntity<Approve> updateApprove(@RequestBody Approve approve)
	{
		return new ResponseEntity<Approve>(approveService.saveApprove(approve), HttpStatus.OK);
	}
	
	
	@DeleteMapping("/deleteApprove")
	public ResponseEntity<String> deleteApproveById(@RequestParam("id") Long id)
	{
		return new ResponseEntity<String>(approveService.deleteApprove(id), HttpStatus.OK);
	}
	
	
	@GetMapping("/findById")
	public ResponseEntity<Optional<Approve>> findById(@RequestParam("id") Long id) 
	{
		return new ResponseEntity<Optional<Approve>>(approveService.findById(id), HttpStatus.OK);
	}
}