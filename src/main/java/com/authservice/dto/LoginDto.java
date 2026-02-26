// when user submit username & password from postman it will go to LoginDto


package com.authservice.dto;

public class LoginDto {
// using stter setter , we can use Lombok also.
	private String username;
	private String password;
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	// this username & password needs to submit in controller layer
}
