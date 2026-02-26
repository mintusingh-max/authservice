package com.authservice;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class A {
public static void main(String[] args) {
	
	// In this class we will see how do we encrypt our password
    // so to encrypt we have new BCryptPasswordEncoder()
	PasswordEncoder passwordEncoder =new BCryptPasswordEncoder(); // this obj(new) address we storing inside PasswordEncoder interface reference variable
	//BCryptPasswordEncoder comes security package
	System.out.println(passwordEncoder.encode("test")); // onece we have this obj passwordEncoder supplying plain password to it
    // passwordEncoder.encode(test) - this encoded method in which supplying test(password) as raw format

// RUN THIS AS A JAVA APPLICATION TO CHECK PASSWORD ENCRYPTED

}
}
