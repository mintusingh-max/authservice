// how DaoAuthenticationProvider will give username to UserDetailsService
//for that we create class 'CustomUserDetailsService

package com.authservice.service;

 
import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.authservice.entity.User;
import com.authservice.repository.UserRepository;



@Service
// step 1 - i am developing 1 CustomUserDetailsService class that implement UserDetailsService
public class CustomerUserDetailsService implements UserDetailsService{
	// UserDetailsService(interface) that has an abstract method loadUserByUsername i am implementing that method 
	// this method takes username from DaoAuthenticationProvider & using userRepository it search in the db
	
	@Autowired
	private UserRepository userRepository;
	// step 3
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	//  (String username) which is given by DaoAuthenticationProvider
		 
		// to search that username we have method UserRepository
	User user =	userRepository.findByUsername(username); // if username found  it will return User obj((user.getUsername(),user.getPassword()) which has username & password
	 // & return but the password is encoded which again we need to decrypt 
	// so go go config & use(authProvider.setUserDetailsService(customUserDetailsService))
	return new org.springframework.security.core.userdetails.User(user.getUsername(),user.getPassword(),Collections.singleton(new SimpleGrantedAuthority(user.getRole())));
	// to this User we are setting up the password & username & role
	// User is coming from(org.springframework.security.core) security package not from my entity class
	// this username & password we need to verify 
	
	// to decrypt password  we will create obj of customUserDetailsService which has method loadUserByUsername
	  
	}


}
