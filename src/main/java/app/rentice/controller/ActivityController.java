package app.rentice.controller;

import app.rentice.dto.ActivityDto;
import app.rentice.dto.SALDto;
import app.rentice.model.Activity;
import app.rentice.model.SAL;
import app.rentice.service.ActivityService;
import app.rentice.service.SALService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activity")
@CrossOrigin(origins = "http://localhost:4200",allowCredentials = "true",maxAge = 3600)
public class ActivityController {

    @Autowired
    ActivityService activityService;

    @GetMapping("/findAllActivity")
    public ResponseEntity<List<Activity>> findAllActivity(){
        return new ResponseEntity<List<Activity>>(activityService.findAllActivity(),HttpStatus.OK);
    }

    @PostMapping("/saveActivity")
    public ResponseEntity<Activity> saveSAL(@RequestBody ActivityDto activityDto){
        return new ResponseEntity<Activity>(activityService.saveActivity(activityDto), HttpStatus.OK);
    }

    @PutMapping("/updateActivity")
    public ResponseEntity<Activity> updateActivity(@RequestBody Activity activity){
        return new ResponseEntity<Activity>(activityService.updateActivity(activity),HttpStatus.OK);
    }

    @DeleteMapping("/deleteActivity/{idActivity}")
    public ResponseEntity<String> deleteActivityById(@PathVariable("idActivity") Long idActivity){
        return new ResponseEntity<String>(activityService.deleteActivityById(idActivity),HttpStatus.OK);
    }

    @GetMapping("/findActivityBySAL/{idSAL}")
    public ResponseEntity<List<Activity>> findActivityBySAL(@PathVariable("idSAL") Long idSAL){
        return new ResponseEntity<List<Activity>>(activityService.findActivityBySAL(idSAL),HttpStatus.OK);
    }

    @GetMapping("/findActivityById/{idActivity}")
    public ResponseEntity<Activity> findActivityById(@PathVariable("idActivity") Long idActivity){
        return new ResponseEntity<Activity>(activityService.findActivityById(idActivity),HttpStatus.OK);
    }
}
