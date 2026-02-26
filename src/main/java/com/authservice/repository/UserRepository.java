package com.authservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.authservice.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{
	
	
	User findByUsername(String username); // i need to call this method from feignClient
	User findByEmail(String email);
	boolean existsByUsername(String username); //existBy will check username if it exists 
	boolean existsByEmail(String email);

}
