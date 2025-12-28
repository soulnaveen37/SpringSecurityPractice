package com.example.demo.Service;

import java.util.List;

import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.Config.JwtService;
import com.example.demo.Entity.Employeedto;
import com.example.demo.Repo.EmployeeRepository;
import com.example.demo.dto.JwtResponse;



@Service
public class EmployeeService {
   private	BCryptPasswordEncoder password = new BCryptPasswordEncoder(12);
	@Autowired
	private EmployeeRepository Repo;
	@Autowired 
	AuthenticationManager authManager;
	@Autowired
	public JwtService jwtservice;
	
	
	public void saveemp(Employeedto emp) {
		emp.setPassword(password.encode(emp.getPassword()));
		Repo.save(emp);
	}


	public List<Employeedto> get() {
		// TODO Auto-generated method stub
		return Repo.findAll();
	}


//	public String verify(Employeedto emp) {
//		org.springframework.security.core.Authentication authentication = authManager.authenticate(new UsernamePasswordAuthenticationToken(emp.getUsername(), emp.getPassword()));
//		if(authentication.isAuthenticated()) return jwtservice.generateToken(emp.getUsername());
//		return "fail";
//	}
	public JwtResponse verify(Employeedto emp) {

	    org.springframework.security.core.Authentication authentication =
	            authManager.authenticate(
	                    new UsernamePasswordAuthenticationToken(
	                            emp.getUsername(),
	                            emp.getPassword()
	                    )
	            );

	    if (authentication.isAuthenticated()) {

	        String accessToken =
	                jwtservice.generateAccessToken(emp.getUsername());

	        String refreshToken =
	                jwtservice.generateRefreshToken(emp.getUsername());

	        return new JwtResponse(accessToken, refreshToken);
	    }

	    throw new RuntimeException("Invalid username or password");
	}


}
