package com.sheik.User_Management.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.sheik.User_Management.DTO.AuthResponse;
import com.sheik.User_Management.DTO.LoginRequest;
import com.sheik.User_Management.DTO.RegisterRequest;
import com.sheik.User_Management.Service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	
	@Autowired
	private AuthService authService;
	
	@PostMapping("/register")
	public AuthResponse register(@RequestBody RegisterRequest request) {
	return authService.register(request);	
	}
	
	@PostMapping("/login")
	public AuthResponse login(@RequestBody LoginRequest request) {
		return authService.login(request);
	}

}
