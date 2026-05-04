package com.sheik.User_Management.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sheik.User_Management.DTO.AuthResponse;
import com.sheik.User_Management.DTO.LoginRequest;
import com.sheik.User_Management.DTO.RegisterRequest;
import com.sheik.User_Management.Service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	
	
	private AuthService authService;
	
	
	public AuthController(AuthService authService) {
		this.authService=authService;
	}
	
//	
//	  @Autowired
//	    private AuthenticationManager authenticationManager;
	
	@PostMapping("/register")
	public AuthResponse register(@Valid @RequestBody RegisterRequest request) {
	return authService.register(request);	
	}
	
	@PostMapping("/login")
	public AuthResponse login(@Valid @RequestBody LoginRequest request) {
		
		return authService.login(request);
	}

}
