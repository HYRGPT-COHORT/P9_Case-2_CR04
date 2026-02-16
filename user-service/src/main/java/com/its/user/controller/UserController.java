package com.its.user.controller;
 
 
 
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.its.user.dto.LoginRequestDTO;
import com.its.user.dto.SignUpDTO;
import com.its.user.dto.UserDetailsDTO;
import com.its.user.exception.UnauthorisedAccessException;
import com.its.user.exception.UserAlreadyExistsException;
import com.its.user.exception.UserNotFoundException;
import com.its.user.service.UserService;

import jakarta.validation.Valid;

@RestController

@RequestMapping("/users")

public class UserController {

	private UserService userService;

	public UserController(UserService userService) {

		super();

		this.userService = userService;

	}


	//Retrive details of a specific user by userID

	//{userId} is a pathVariable

	@GetMapping("/{userId}")

	public ResponseEntity<?> getUserById(@PathVariable int userId) throws UserNotFoundException{

		return ResponseEntity.ok(userService.getById(userId));

	}


	//create a new user

	@PostMapping("/user")
	public ResponseEntity<?> signUp(@Valid @RequestBody SignUpDTO userSignUPDetails) throws UserAlreadyExistsException{
		 UserDetailsDTO created = userService.addUser(userSignUPDetails);
 
		    Map<String, Object> body = new LinkedHashMap<>();
		    body.put("message", "User created successfully");
		    body.put("data", created);
 
		    return ResponseEntity.ok(body);
	}
	
//authenticate a user and log them in
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequestDTO userDetails) throws UnauthorisedAccessException{
		 UserDetailsDTO logedIn = userService.validateUser(userDetails);
 
		    Map<String, Object> body = new LinkedHashMap<>();
		    body.put("message", "User login successfully");
		    body.put("data", logedIn);
		return ResponseEntity.ok(body);
	}

	

	//Retrive a list of all users

	@GetMapping("/users")

	public ResponseEntity<?> getAllUsers(){

		return ResponseEntity.ok(userService.getAllUserDetails());

	}
	
	
	@GetMapping("/{userId}/issues")
	public ResponseEntity<?> getIssuesByUserId(@PathVariable int userId) throws UserNotFoundException{
		
		return ResponseEntity.ok(userService.getIssuesByUserId(userId));
	}
	
	
	
	 @GetMapping("/email/{email}/issues")
	public ResponseEntity<?> getIssuesByUserEmail(@PathVariable String email) throws UserNotFoundException{
		 
		return ResponseEntity.ok(userService.getIssuesByUserEmail(email));
	}

}

 