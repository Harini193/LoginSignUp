package com.login.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.login.model.User;
import com.login.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	//Register
	public String registerUser(User user) {
		
		if(userRepository.findByEmail(user.getEmail()) != null) {
			return "Email already exists!";
		}
		
		userRepository.save(user);
		return "User registered successfully!";
	}
	
	//Login
	public String loginUser(String username, String password) {
		User user=userRepository.findByUsername(username);
		
		if(user == null) {
			return "User not found!";
		}
		
		if(!user.getPassword().equals(password)) {
			return "Wrong password!";
		}
		
		return "Login successful!";
	}
}
