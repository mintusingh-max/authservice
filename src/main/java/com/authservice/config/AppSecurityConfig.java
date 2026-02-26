package com.authservice.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.authservice.service.CustomerUserDetailsService;
 

@Configuration // configuration class run automatically
@EnableWebSecurity // this is a security feature that i am going to implement for web appln for http request those http request will go under configuration like open, authenticated, authorization
//these 2 annotaion are for Http request
//
public class AppSecurityConfig {
	
	
	@Autowired
	private CustomerUserDetailsService customerUserDetailsService;
	
	@Autowired
	private JwtFilter filter;
	
	// FOR clear understanding go to word document
	
	// using swager instead of postman , to use this i have added dependency
	// so i am creating 1 private String array bcoz mainatainibilty will become easier
	private String[] openurl= { // any url keeps to be open we will add here 'register is now open url'
			"/api/v1/auth/register",
	        "/api/v1/auth/login",
	        "/api/v1/auth/update-password",
	        "/v3/api-docs/**",
	        "/swagger-ui/**",
	        "/swagger-ui.html",
	        "/swagger-resources/**",
	        "/webjars/**"
	       // "/api/v1/welcome/message"
	    
	    };

	

	
	
	
	@Bean // this bean will return BCryptPasswordEncoder & give it to IOC 
	 	    public PasswordEncoder getEncoder() {//This is a custom method named getEncodedPassword() that returns an instance of BCryptPasswordEncoder, which implements the PasswordEncoder interface from Spring Security.
		return new BCryptPasswordEncoder();
	}
	

	// here we will configure
	//1.how to keep url open 
	//2, url authenticated 
	//3authroization


// adding spring security filter chain whose return type is SecurityFilterChain
// 	HttpSecurity is a class that comes from security package
	// HttpSecurity class what this does?- whatever incoming http request that we are making 
	// that http request information will come to 'http' ( when i go to browser & hit request that will come here in http
	
	//Basically what happen when we make request from any url(http://localhost:8081/message)
	// that request get store in this obj(http) & 
	// on that request what we need to do should we keep that url open/authenticated/3authroization 
	// or should we make taht role base authentication 
	
	// the moment when we hit request with url obj get created(http)
	
@Bean// this http request(obj) we have, in that we will put configuration details that obj details 
// are given to spring IOC , SPRING IOC Will study this obj configuration details & take 
// accordingly spring security measures (how to do this - we will use http.authorizeRequests)

	public SecurityFilterChain securityConfig(HttpSecurity http) throws Exception{ // this will create obj of http & give it to IOC
	//securityConfig whose return type is SecurityFilterChain(which comes from security package)
	
	
	
	http.authorizeHttpRequests( req -> {
		req.requestMatchers(openurl)
		.permitAll()
//		req.anyRequest().permitAll(); // any url request is coming, this line will permit all request
	//req.requestMatchers("/api/v1/auth/register").permitAll() // here i will give that url which we want to keep open, in aove all was open here only giving that url only which we want to keep open other will be restricted
	//	req.requestMatchers(openurl).permitAll()// instead of using above url using this variable 'openurl' which is form swager
		
		 .requestMatchers("/api/v1/welcome/message").hasAnyRole("USER","ADMIN") //hasRole for specific like USER or ADMIN any one
	//	.requestMatchers("/api/v1/welcome/message").hasAnyRole("USER","ADMIN")
		.anyRequest().authenticated();
		
	     //.httpBasic(); // if we reomove this we can't login as form like giving username & password
	}) 
	
	.authenticationProvider(authProvider()) // this is for role authenticated
	.addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class)
	.httpBasic();
	
	// we will use lambda expression (->java 8  feature)
	// what this lambda expression does whatever url request is coming to(http.authorizeHttpRequests) this 
	// obj address automatically go to (req)variable
	return http.csrf().disable().build(); // this will take care of generating http obj
}


// FOr LOgin
@Bean // this will create 1 authenticationManager Obj when config file run , it will give it to IOC & IOC will inject that bean to Authentication Mnager

  public AuthenticationManager authManager(AuthenticationConfiguration config) throws Exception{// here authManager is mehtod which can be anything but parameter should be same
  return config.getAuthenticationManager();
  
}
//to verify username & password 

 
	// when we create obj of CustomUserDetailsService(Which is my class name) 
	// & when i do D.I of my customUserDetailsService obj that has already method 
	// loadUserByUsername to this method DaoAuthenticationProvider has to supply the usernaem
	// to supply we will use authProvider

	
	@Bean
public AuthenticationProvider authProvider() {
		
		// step 2
	DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
	//DaoAuthenticationProvider further will give it to customUserDetailsService
		// customUserDetailsService will take that username & search that in the db , if found it will return 
	
	// Note DaoAuthenticationProvider has username & password which is given by username , so i am telling take this 'DaoAuthenticationProvider' & go to customUserDetailsService
	
	// customUserDetailsService  we don't have create class for that & there we will suuply  username given by DaoAuthenticationProvider
	
	
	
	//NOTE customUserDetailsService has username & password which is found in db
	
	// we nee to compare both  of this but the password which is present in customUserDetailsService has encoded
	// so i will use decryption technique (authProvider.setUserDetailsService(customUserDetailsService)) , so automatically it will compare actual password with expected password 
		
		// how DaoAuthenticationProvider will give username to UserDetailsService for that we will create 1 class 'CustomUserDetailsService
		
	
	authProvider.setUserDetailsService(customerUserDetailsService);
	//step 4
	// we nee to compare both  of this but the password which is present in customUserDetailsService has encoded
		// so i will use decryption technique (authProvider.setUserDetailsService(customUserDetailsService)) , so automatically it will compare actual password with expected password 
			
			// how DaoAuthenticationProvider will give username to UserDetailsService for that we will create 1 class 'CustomUserDetailsService
	authProvider.setPasswordEncoder(getEncoder());
 // to decrypt password again to 
		// authProvider iam supplying getEncodedPassword
	return authProvider; // authProvidwe will return final result from where it is called in 'AuthController'
}
}










