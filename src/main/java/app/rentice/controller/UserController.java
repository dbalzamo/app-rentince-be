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

import app.rentice.model.User;
import app.rentice.service.UserService;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "http://localhost:4200",allowCredentials = "true",maxAge = 3600)
public class UserController
{
	@Autowired
	private UserService userService;
	
	@GetMapping("/findAllUsers")
	public ResponseEntity<List<User>> findAllUsers()
	{
		return new ResponseEntity<List<User>>(userService.findAllUser(),HttpStatus.OK);
	}
	
	@GetMapping("/findUserById/{id}")
	public ResponseEntity<User> findUsersById(@PathVariable("id") Long idUser)
	{
		return new ResponseEntity<User>(userService.findUserById(idUser),HttpStatus.OK);
	}
	
	@PostMapping("/saveUser")
	public ResponseEntity<User> saveUser(@RequestBody User user)
	{
		return new ResponseEntity<User>(userService.saveUser(user),HttpStatus.OK);
	}
	
	@PutMapping("/updateUser")
	public ResponseEntity<User> updateUser(@RequestBody User user)
	{
		return new ResponseEntity<User>(userService.saveUser(user),HttpStatus.OK);
	}
	
	
	@DeleteMapping("/deleteUser/{id}")
	public ResponseEntity<String> deleteUserById(@PathVariable("id") Long idUser)
	{
		return new ResponseEntity<String>(userService.deleteUserById(idUser),HttpStatus.OK);
	}
}
