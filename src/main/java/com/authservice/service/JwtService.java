package com.authservice.service;

 
import org.springframework.stereotype.Service;
import java.util.Date;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

@Service
//step 1 add dependency
//STEP 2 generate the code , SO when this method 'generateToken' will be called it will generate a token
public class JwtService {

	// creating variable 'SECRET_KEY' with type final
private static final String SECRET_KEY = "my-super-secret-key"; // this is secret key that we want to apply on the token while generating
//token which will match with 'API-Gateway'
//public class JwtAuthenticationFilter implements GlobalFilter{
//private static final String SECRET_KEY = "secret12345";



// this secret is very important bcoz the decryption of this token can be done by the code who has this secret key
// so while generating the token we will apply secret key & decryption of the token which means while i am verifiying the token i will decrypt , only that programme can decrypt the token who has got secret key 
// when i generate token there are 3 parts of the token
// 1 . Header
// 2 .PayLoad
// 3.SECRET_KEY

private static final long EXPIRATION_TIME = 86400000; // Expiry time of the token

public String generateToken(String username, String role) {// IN order to generate the token i am supplying username & role to it
   // simple logic to learn CSCIES
	 return JWT.create() // creating a token or token type is JWT 
			 .withSubject(username) //username
			 .withClaim("role", role)//role
			
			// creating a token( username,role, expiry) goes to payload 
			.withIssuedAt(new Date()) // current date
			.withExpiresAt(new Date(System.currentTimeMillis() + EXPIRATION_TIME)) // in the date constructor(new Date) if we write System.currentTimeMillis() - than it will give date&time in millisecond to that i am applying the expiring time MS  , So if CurentTimeMills is 20 + EXPIRATION_TIME is 20 it will expire in 40 MS
			//current Date covert that into millisecond to that i am adding expiry time
			.sign(Algorithm.HMAC256(SECRET_KEY));
	   
	 
	 
	         // our token consists 3 things when we generate a token
	         // the token require a (header)header requires a algorithm & TOKEN
	         // this is algorithm(Algorithm.HMAC256) that goes to header 
	         // PAYLOAD consist of (username,role, expiry)
	
	         // SECRET_KEY - this is the signature i am applying it on the token & this 
	          // SECRET_KEY will be kept in the signature part of our token 
	       
	
	// QUES - tell me how are you generating a TOKEN?
	// ANS IN the JWT Service i will be developed 1 method 
	// public String generateToken to that method supplying username & role 
	// than i will use JWT.create()
	// with Subject giving username, with claim i am giving role, & than IssuedAT(WHAT was the exact time it was issued AT)

	
	//STEP 3 - IN ORDER TO CALL THIS GENERATE TOKEN IN THE LOGIN PART GO under 'isAuthenticated' i have to generate a JWT token
	// add these 2 lines
	//String jwtToken = jwtService.generateToken(dto.getUsername(),// generating a token
	//authenticate.getAuthorities().iterator().next().getAuthority());// this line is for role

}
//steps -3  To validate the token which is coming from JwtFilter class	
public String validateTokenAndRetrieveSubject(String token) { // this token is coming  from JwtFilter 
	//QUES - CAN U EXPLAIN THE STRUCTURE OF TOKEN - 
// 	ANS :Header , PayLoad, Signature
	
	//In order to validate the token 1st we have to apply the signature(secret_key) , without applying signature decryption OF token can't be happen
    return JWT.require(Algorithm.HMAC256(SECRET_KEY)) // JWT.require take the Algorithm apply the SECRET_KEY 
    		
    		// Algorithm uses HMAC256(THIS IS the secret key apply the secret key 
       // this Algorithm use to encrypt same Algorithm use to decrypt
    	
    		.build() // after decrypt build verify the token
        .verify(token)// the verify token now check whether the token is expired or not , is the structure of the token propered
        .getSubject(); // after verify everything correct getSubject will extract the 'username' from 'token'& it will return the username
        
       // username will go from where it is called(filter_class)
    
// Algorithm using to decrypt SECRET_KEY & same algorithm used to encrypt 
    // token hold(username, role, expiry_time&issued_at) this i am storing 'String username'
}}

