package com.authservice.controller;

import org.springframework.security.core.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.authservice.dto.APIResponse;
import com.authservice.dto.LoginDto;
import com.authservice.dto.UserDto;
import com.authservice.entity.User;
import com.authservice.repository.UserRepository;
import com.authservice.service.AuthService;
import com.authservice.service.JwtService;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
	@Autowired
	private UserRepository repository;  // in order to use feign client
	
	@Autowired
	 private AuthenticationManager authManager; //in order to create obj of authenticationManager SPRING IOC doesn't have information which obj to create so we will go Config file & add a @Bean

	@Autowired
	private JwtService jwtService; // for JWT Token
	
	//injecting a bean called authservice
	 @Autowired
	private AuthService authService;
	
 @PostMapping("/register")
	// response will bE APIResponse & type will String & method name register 
	public ResponseEntity<APIResponse<String>>register(@RequestBody UserDto dto){
		// this is where out data wil come from postman to controller it will call service layer
	 // service layer will take the UserDto will 1st check does the user exist , email exist
	 // if everything is false it will encrypt the password 
	 // update 
	 // than copy the data using BeanUtils from userDto to user
	 // user obj will encrypt the password
	 // finally data goes to db as encrypted password
	 
	 //using authService to register the user which will return response
	APIResponse<String>response = authService.register(dto);
	// whether the email exists , user exists, or whether the data is saved all respone is coming in a structure format called APIResponse(ehich consist of msg,status,data)
	
	return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus())); // supplying response every time the status code will be different depending on the condition like 200,500
	// like if the email is already registered it will return 500
	// if email is save it wwill return 201
	}   
 
 
 

 //step 1 
//for login module we r creating this method

 @PostMapping("/login")
 
  public ResponseEntity<APIResponse<String>> login(@RequestBody LoginDto dto) { //from Postman we will send user&password (LoginDto dto) , this will go to A.M
  // returning R.E With APIResponse with String message
	  
	 APIResponse<String> response = new APIResponse<>();
	 // returning username & password to A.M For this we will create 1 class UsernamePasswordAuthenticationToken
	 UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(dto.getUsername(),dto.getPassword()); // token obj has username(dto.getusername) & password which user has supplied that dto has (LoginDto dto)
 	 
 
	
	 try {
		Authentication authenticate=	authManager.authenticate(token); // now here token obj has username & password which A.M automatic take this 
			// & give it to DaoAuthenticationProvider
			 // DaoAuthenticationProvider we don't have add @Bean in config
		
		// step 5 
		//return ; 
		
		
		 if(authenticate.isAuthenticated()) { // if true return 
			 
			 // adding these 2 lines for JWT TOKEN
			 // jwtService Is not here so we will do dependency injection
			 // if login successfull generate JWT Token HOW ( Get the username & role/getAuthority)
	String jwtToken = jwtService.generateToken(dto.getUsername(),// generating a token
	authenticate.getAuthorities().iterator().next().getAuthority());// this line is for role

			 
			 
			 response.setMessage("Login Sucessful");
			 response.setStatus(200);
			 //response.setData("User has logged"); // change to JWT Token
			 response.setData(jwtToken);
			 return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));
		 }
	} catch (Exception e) { // if authentication failed return
		e.printStackTrace();
	}
	
	 response.setMessage("Failed");
	 response.setStatus(401);
	 response.setData("Un-Authorized Access");


	 return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus())); //// final result will be return here from where DaoAuthentication Manager was called
 }
 @GetMapping("/get-user")
// Building this method to using feign client 
 // 
 public User getusersByUserName(@RequestParam String username) {
	User user =repository.findByUsername(username); // calling findByUsername supplying username which will return user obj
	return user;
}
}
	 
 
	 
	 
	 
	 
	 
