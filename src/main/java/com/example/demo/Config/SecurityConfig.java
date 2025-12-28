package com.example.demo.Config;

import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.authentication.configurers.userdetails.DaoAuthenticationConfigurer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Autowired
	public JwtAuthFilter jwtauthfilter;
	
	@Bean
	public SecurityFilterChain scurityfilterchain(HttpSecurity http) {
		return http.
				csrf(customizer->customizer.disable())
				.authorizeHttpRequests(request->request.
						requestMatchers("/employee/register","/employee/login").permitAll()
						.anyRequest().authenticated())
				
				.httpBasic(Customizer.withDefaults())
				.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.addFilterBefore(jwtauthfilter, UsernamePasswordAuthenticationFilter.class)
				.build();
	}
	
	@Bean
	public AuthenticationProvider Authen(UserDetailsService user) {
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider(user);
		provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
	
		return provider;
		
	}
	@Bean
	
	public AuthenticationManager authentication(AuthenticationConfiguration config) {
		return config.getAuthenticationManager();
	}

}
