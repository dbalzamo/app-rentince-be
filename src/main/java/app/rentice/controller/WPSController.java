package app.rentice.controller;

import java.util.List;
import java.util.Optional;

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

import app.rentice.model.WorkProgressStatuts;
import app.rentice.service.WorkProgressStatusService;

@RestController
@RequestMapping("/api/wps")
@CrossOrigin(origins = "http://localhost:4200",allowCredentials = "true",maxAge = 3600)
public class WPSController {

	@Autowired
	private WorkProgressStatusService wpsService;
	
	
	@GetMapping("/findAllWps")
	public ResponseEntity<List<WorkProgressStatuts>> findAllWps()
	{
		return new ResponseEntity<List<WorkProgressStatuts>>(wpsService.findAllWps(), HttpStatus.OK);
	}
	
	
	@GetMapping("/findWpsById/{id}")
	public ResponseEntity<Optional<WorkProgressStatuts>> findWpsById(@PathVariable("id") Integer idWps)
	{
		return new ResponseEntity<Optional<WorkProgressStatuts>>(wpsService.findById(idWps), HttpStatus.OK);
	}
	
	
	@PostMapping("/saveWps")
	public ResponseEntity<WorkProgressStatuts> saveWps(@RequestBody WorkProgressStatuts wps)
	{
		return new ResponseEntity<WorkProgressStatuts>(wpsService.saveWps(wps), HttpStatus.OK);
	}
	
	
	@PutMapping("/updateWps")
	public ResponseEntity<WorkProgressStatuts> updateWps(@RequestBody WorkProgressStatuts wps)
	{
		return new ResponseEntity<WorkProgressStatuts>(wpsService.saveWps(wps), HttpStatus.OK);
	}
	
	
	@DeleteMapping("/deleteWps")
	public ResponseEntity<String> deleteWpsById(@RequestParam("id") Integer idWps)
	{
		return new ResponseEntity<String>(wpsService.deleteWpsById(idWps), HttpStatus.OK);
	}

}