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
import org.springframework.web.bind.annotation.RestController;

import app.rentice.model.WpsStep;
import app.rentice.service.WpsStepService;

@RestController
@RequestMapping("/wpsStep")
@CrossOrigin(origins = "http://localhost:4200",allowCredentials = "true",maxAge = 3600)
public class WpsStepController {
	
	@Autowired
	public WpsStepService wpsStepService;
	
	@GetMapping("/findAllWpsStep")
	public ResponseEntity<List<WpsStep>> findAllWpsStep()
	{
		return new ResponseEntity<List<WpsStep>>(wpsStepService.findAllWpsStep(),HttpStatus.OK);
	}
	
	@GetMapping("/findWpsStepById/{id}")
	public ResponseEntity<WpsStep> findWpsStepById(@PathVariable("id") Integer idWpsStep)
	{
		return new ResponseEntity<WpsStep>(wpsStepService.findWpsStepById(idWpsStep),HttpStatus.OK);
	}
	
	@PostMapping("/saveWpsStep")
	public ResponseEntity<String> saveWpsStep(@RequestBody WpsStep wpsStep)
	{
		return new ResponseEntity<String>(wpsStepService.saveWpsStep(wpsStep),HttpStatus.OK);
	}
	
	@PutMapping("/updateWpsStep")
	public ResponseEntity<String> updateWpsStep(@RequestBody WpsStep wpsStep)
	{
		return new ResponseEntity<String>(wpsStepService.saveWpsStep(wpsStep),HttpStatus.OK);
	}
	
	@DeleteMapping("/deleteWpsStepById/{id}")
	public ResponseEntity<String> deleteWpsStepById(@PathVariable("id") Integer idWpsStep)
	{
		return new ResponseEntity<String>(wpsStepService.deleteWpsStep(idWpsStep),HttpStatus.OK);
	}
	
}
