package com.example.demo.Config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Employeedto;
import com.example.demo.Repo.EmployeeRepository;

@Service
public class MyUserDetailService implements UserDetailsService {
    @Autowired
	private EmployeeRepository repo;
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		Employeedto emp =  repo.findByUsername(username);
		
		if(emp==null) {
			throw new UsernameNotFoundException("not found");
		}
		return new UserPrinciple(emp);
	}

}
