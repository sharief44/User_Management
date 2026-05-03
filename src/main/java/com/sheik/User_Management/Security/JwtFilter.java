package com.sheik.User_Management.Security;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.sheik.User_Management.Service.CustomUserDetailsService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {
	
	
	private final JwtUtil jwtUtil;
	
	
	private final CustomUserDetailsService customeUserDetailsService;
	
	public JwtFilter(JwtUtil jwtUtil,CustomUserDetailsService customeUserDetailsService) {
		this.jwtUtil=jwtUtil;
		this.customeUserDetailsService=customeUserDetailsService;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String authHeader = request.getHeader("Authorization");
		
		if(authHeader !=null && authHeader.startsWith("Bearer")) {
			
			String token = authHeader.substring(7);
			String email=jwtUtil.extractEmail(token);
			
			
			UserDetails userDetails = customeUserDetailsService.loadUserByUsername(email);
			
			UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
			
			SecurityContextHolder.getContext().setAuthentication(authToken);
		}
		
		filterChain.doFilter(request, response);
	
		
	}
	
	
}
