package com.sheik.User_Management.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.sheik.User_Management.DTO.AuthResponse;
import com.sheik.User_Management.DTO.LoginRequest;
import com.sheik.User_Management.DTO.RegisterRequest;
import com.sheik.User_Management.Entity.User;
import com.sheik.User_Management.Repository.UserRepository;
import com.sheik.User_Management.Security.JwtUtil;

@Service
public class AuthService {
	@Autowired
	private  UserRepository repo;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	@Autowired
    private  PasswordEncoder passwordEncoder;


	
	public AuthResponse register(RegisterRequest request) {
		 
		User user  = new User();
		user.setUserName(request.getName());
		user.setEmail(request.getEmail());
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		user.setRole("USER");
		repo.save(user);
		
		String token= jwtUtil.generateToken(user.getEmail());
		
		return new AuthResponse(token);
	}
	
	public AuthResponse login(LoginRequest request) {

	    User user = repo.findByEmail(request.getEmail())
	        .orElseThrow(() -> new RuntimeException("User not found"));

		if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
	        throw new RuntimeException("Invalid credentials");
	    }

	    String token = jwtUtil.generateToken(user.getEmail());

	    return new AuthResponse(token);
	}}

