package com.authservice.service;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.authservice.dto.APIResponse;
import com.authservice.dto.UserDto;
import com.authservice.entity.User;
import com.authservice.repository.UserRepository;

@Service
public class AuthService {
	@Autowired // HERE When we use this IOC know which obj to create 
	// passwordEncode - we r creating reference variable obj of PasswordEncoder
	private PasswordEncoder passwordEncoder; // this will thow an error bcoz spring IOC can't create bean bcoz 
// when there are 3rd party library we r using our IOC doesn't have information about which obj to create
	// so we have to tell our IOC that whenever passwordencoder variable is used u have to create bean  of the 
	// type new BcryptPasswordEncoder , in order to tell this to IOC in config class we will add 1
	// any methodName getEncodedPassword

	
@Autowired
	private UserRepository userRepository;
public APIResponse<String>	register(UserDto userDto){ // creating register method
//this method will return APIResponse with return type String bcoz we
		//	have made  APIResponse class as generic<>
// private T data will be covert to private String data

	//here we can't directly register the user ,
	//so we will check username,emaiId if exist we will not allowed him to register
	// than we encode the password before saving to the database
	
	
	
APIResponse<String> response = new APIResponse<>();
// exists method will return true or false , if exists return true else false
// if true will return APIRESPONSE<String> with type String & call this OBJ as  response

//check wheteher username exists
if(userRepository.existsByUsername(userDto.getUsername())){ // Username comes to userDto
// in this response obj we will set the message & status
 response.setMessage("registration failed");
 response.setStatus(500);
 response.setData("user with username already exists");
 return response; // if true return response from here
}
			
//check wheteher email exists
if(userRepository.existsByEmail(userDto.getEmail())){
	 
	//in this response obj we will set the message & status
response.setMessage("registration failed");
response.setStatus(500);
response.setData("user with email already exists");
return response; // if true return response from here
	
}
// if both the above condition false
//  step 1 - encode the password using passwordEncoder ,before saving it to database
// step 2 - save user & return response as APIResponse

String encryptedPassword = passwordEncoder.encode(userDto.getPassword()); // we will get raw password from userDto
   // take userDto & copy to userEntity 
   User user = new User();
// HOW TO copy - Spring provide class called BeanUtils 
   // instaed of modelmapper using Beansutil
		 BeanUtils.copyProperties(userDto, user); // all our userDto entity will go to user as a raw password
		 user.setPassword(encryptedPassword); // converting raw password in to encryptedPassword
	
		 user.setRole("ROLE_USER"); 
		 user.setRole("ROLE_ADMIN"); 
		 User savedUser = userRepository.save(user); // finally save the user & returen response as API response

		  if (savedUser==null ){// null means if something went wrong 
			  // BUILDING custom exception
			  
}
  // if every thing is ok & user save data 
response.setMessage("registration completed");
response.setStatus(201);
response.setData("user has been registered");
return response; // if true return response from here
	
}
	}

