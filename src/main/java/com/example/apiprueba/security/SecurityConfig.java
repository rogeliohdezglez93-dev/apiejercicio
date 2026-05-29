package com.example.apiprueba.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@EnableWebSecurity
@Configuration
public class SecurityConfig {
	
	private JwtAuthorizationFilter jwtAuthorizationFilter;

	public SecurityConfig(JwtAuthorizationFilter jwtAuthorizationFilter) {
		this.jwtAuthorizationFilter = jwtAuthorizationFilter;
	}




	@Bean
	public SecurityFilterChain configure(HttpSecurity http) throws Exception {

		http.csrf((csrf) -> csrf.disable())
				.authorizeHttpRequests(auth -> auth.requestMatchers("/login").permitAll()
						.anyRequest().authenticated())
				.addFilterAfter(jwtAuthorizationFilter, UsernamePasswordAuthenticationFilter.class);
;

		return http.build();
	}

}
