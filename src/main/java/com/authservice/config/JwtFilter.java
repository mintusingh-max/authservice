// with the url when we send the token which i am getting after login 
// to extract the token or  validate the token in backend i am creating this Filterclass 

//QUES - what filter class does 
//ANS - from the url HEADER fetching the JWT TOKEN & VALIDATING



package com.authservice.config;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

 
import com.authservice.service.CustomerUserDetailsService;
import com.authservice.service.JwtService;

import java.io.IOException;

@Component  // or @Service
public class JwtFilter extends OncePerRequestFilter { //JwtFilter has to extend OncePerRequestFilter
	   @Autowired
	    private JwtService jwtService;

	    @Autowired
	    private CustomerUserDetailsService userDetailsService;
	    
	  
     // OncePerRequestFilter is an abstract class that come spring framework
// which will filter/verify incoming HTTP request based on the token validity 
// OncePerRequestFilter has 1 incomplete method 'doFilterInternal' which has parameter(request & response & FilterChain) 
// FilterChain - this is the default signature method 	    
// request(obj) parameter takes the incoming url request 
	
	
	 

    
	
		
	    @Override
	    // step 1 checking token coming to backend i.e., in console
	    // means when we login we got the token , that token we goes to url header 
	    protected void doFilterInternal(HttpServletRequest request,
	                                    HttpServletResponse response,
	                                    FilterChain filterChain) throws ServletException, IOException {
			// TODO Auto-generated method stub
	    	String authHeader = request.getHeader("Authorization");// inside header there is a key called Authorization, which will give me value(TOKEN) which is storing in authHeader
		// System.out.println(authHeader); //this will print token with 'Bearer ' + space 
		 //Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJtaW50dSIsInJvbGUiOiJST0xFX0FETUlOIiwiaWF0IjoxNzU5NDg5MjU3LCJleHAiOjE3NTk1NzU2NTd9.tQACKrM8K77BVajpPUDCb5FWDICs5rDWoYHp5TOxvSY
     
		 
		 // STEP 2 Ensure that token is not null && starts with 'Bearer '
	 
	
    	if (authHeader != null && authHeader.startsWith("Bearer ")) {
    		String jwt = authHeader.substring(7); // substring will remove first 7 character before token  which is 'Bearer '
	// Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIiwiYWRtaW4iOnRydWUsImlhdCI6MTUxNjIzOTAyMn0.KMUFsIDTnFmyG3nMiGM6H9FNFUROf3wh7SmqJp-QV30

 	
	 // This time Bearer & space has remove bcoz it's a not part of token
	//System.out.println(jwt);
			//eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIiwiYWRtaW4iOnRydWUsImlhdCI6MTUxNjIzOTAyMn0.KMUFsIDTnFmyG3nMiGM6H9FNFUROf3wh7SmqJp-QV30
  
	  
// STEP 3 NOW I have Token Which i have to  validate it for that i am developing method(validateTokenAndRetrieveSubject) JwtService class 
    		
//	This jwt token whatever I have got I will give it to JwtService to validate
//	How to give 
//	JwtService is annotated with @Service
//	So Go JwtFilter 
//	Add 
//	Private JwtService JwtService

	
	String username = jwtService.validateTokenAndRetrieveSubject(jwt); // whatever jwt token i have got giving it to JwtService class  to this method validateTokenAndRetrieveSubject inside this variable 'token'
	 
	// after validating token from (validateTokenAndRetrieveSubject) return username
	//System.out.println(username); //if token successfully validated it will extract the username from token
    	
    	
    	// STEP 4
//WE HAVE USERNAME WE HAVE TO TELL SPRINGSECURITY FOR THIS USER Grant me the permission
//I entered the url 
//URL has token 
//The url With the token comes To JwtFilter has a method doFilterInternal in that there is a request obj(url automatically going to request obj) the request obj has url inside url there is Header request.getHeader("Authorization") extract the token(there is not only token(Bearer with space) I remove it & got the token
//The token which I got I took In JwtService & validating token
//If the is valid & verified it return username from where it is called.

	if(username!= null && SecurityContextHolder.getContext().getAuthentication() == null) {
		// SecurityContextHolder is an area which i will set user details successfully if the token is valid
		// if i will set SecurityContextHolder than only spring security will grant permission to access url 
		// just the token is valid we will not get the response, 
		//token is valid got the username, now take this username set that into SecurityContextHolder
	    // when the token after  validating username details are set into security context holder
		// that's where the spring security now will grant a permission to the user to
		// process the request
	          // how to do now ?
		
		  var userDetails = userDetailsService.loadUserByUsername(username); //since we have got username , take that username call loadUserByUsername supply the username that will return userDetails(obj)
		  // userDetailsService takes the username goes to database get the record put's that 
		  // into user obj of the type (userDetails) 
	      
	
		  // userDetails obj we need to set that into UsernamePasswordAuthenticationToken to this i am supplying (userDetails & Authorities)
		 var authToken =   new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
	
	
		   // setting that token into contextHolder, this is like taking permission from spring security
		   
		   authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request)); // authToken has username & role & password 
		   // to the same obj authToken setting up the url
		   SecurityContextHolder.getContext().setAuthentication(authToken); // in this authToken has username , authToken has url details request so grant permission 
		   // from appSecurityConfig we are checking '.requestMatchers("/api/v1/welcome/message").hasAnyRole("USER","ADMIN")'
	}
    	}
    	filterChain.doFilter(request, response);
	    }
	
}



