package com.app.ecom.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.ecom.dto.UserRequest;
import com.app.ecom.dto.UserResponse;
import com.app.ecom.service.UserService;

@RestController
@RequestMapping("/api")
public class UserController {

	
	private final UserService userService;
	
	public UserController(UserService userService) {
		this.userService=userService;
	}
	
	@GetMapping("/users")
	public ResponseEntity<List<UserResponse>> getAllUser(){
		List<UserResponse> userReponse= userService.fetchAllUsers();
		return new ResponseEntity<>(userReponse,HttpStatus.OK);
	}
	@GetMapping("/users/{id}")
	public ResponseEntity<UserResponse> getUser(@PathVariable Long id){
		UserResponse user=userService.fetchUser(id);
		return new ResponseEntity<>(user,HttpStatus.OK);
	}
		
	
	@PostMapping("/users")
	public ResponseEntity<String> createUser(@RequestBody UserRequest userrequest){
		userService.addUser(userrequest);
		return new ResponseEntity<String>("User Created",HttpStatus.CREATED);
	}
	@PutMapping("/users/{id}")
	public ResponseEntity<String> createUser(@PathVariable Long id,@RequestBody UserRequest user){
		userService.updateUser(id,user);
		return new ResponseEntity<String>("User Updated",HttpStatus.OK);
	}
}
