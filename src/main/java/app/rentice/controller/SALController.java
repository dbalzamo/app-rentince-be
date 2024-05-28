package app.rentice.controller;

import app.rentice.dto.SALDto;
import app.rentice.model.SAL;
import app.rentice.service.SALService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sal")
@CrossOrigin(origins = "http://localhost:4200",allowCredentials = "true",maxAge = 3600)

public class SALController {

    @Autowired
    SALService salService;

    @GetMapping("/findAllSAL")
    public ResponseEntity<List<SAL>> findAllSAL(){
        return new ResponseEntity<List<SAL>>(salService.findAllSAL(), HttpStatus.OK);
    }
    @GetMapping("/getTotalSAL/{idSAL}")
    public ResponseEntity<Double> getTotalSal(@PathVariable("idSAL") Long idSAL){

        return new ResponseEntity<Double>(salService.getTotalSal(idSAL), HttpStatus.OK);

    }

    @PostMapping("/saveSAL")
    public ResponseEntity<SAL> saveSAL(@RequestBody SALDto salDto){
        return new ResponseEntity<SAL>(salService.saveSAL(salDto), HttpStatus.OK);
    }

    @PutMapping("/updateSAL")
    public ResponseEntity<SAL> updateSAL(@RequestBody SAL sal){
        return new ResponseEntity<SAL>(salService.updateSAL(sal),HttpStatus.OK);
    }

    @DeleteMapping("/deleteSAL/{idSAL}")
    public ResponseEntity<String> deleteSALById(@PathVariable("idSAL") Long idSAL){
        return new ResponseEntity<String>(salService.deleteSALById(idSAL),HttpStatus.OK);
    }

    @GetMapping("/findSALByContract/{idContract}")
    public ResponseEntity<List<SAL>> findSALByContract(@PathVariable("idContract") Long idContract){
        return new ResponseEntity<List<SAL>>(salService.findSALByContract(idContract),HttpStatus.OK);
    }

    @GetMapping("/findSALById/{idSAL}")
    public ResponseEntity<SAL> findSALById(@PathVariable("idSAL") Long idSAL){
        return new ResponseEntity<SAL>(salService.findSALById(idSAL),HttpStatus.OK);
    }
}
