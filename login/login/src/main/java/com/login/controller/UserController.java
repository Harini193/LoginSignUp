package com.login.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.login.model.User;
import com.login.service.UserService;

@CrossOrigin(origins="*")
@RestController

@RequestMapping("/api")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	//register
	
	@PostMapping("/signup")
	public String register(@RequestBody User user) {
		return userService.registerUser(user);
	}
	
	//Login
	@PostMapping("/login")
	public String login(@RequestBody User user) {
		return userService.loginUser(user.getUsername(),user.getPassword());
	}
	
}
