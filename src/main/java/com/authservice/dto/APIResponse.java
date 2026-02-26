package com.authservice.dto;
 
public class APIResponse<T> {
	//<T>- THIS is generic 

	// they will structure this with the content we want to send everytime we call an API
	
	private String message;
	private int status;
	private T data; // this T can be replace with String or  class name or INT 
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public T getData() {
		return data;
	}
	public void setData(T data) {
		this.data = data;
	}
//	Whenever from postman i call my restController the rest controller will always send the data back as a API 
//	response, which will make my response as consistent enough for an angular team or an android team to consume 
//	the data with consistency
	// Every time when i send back response back from controller ,
	// we can send it in standard format , so basically bcoz of this we are creating this class 

	 // consuming this response for angular time will become easier
}
