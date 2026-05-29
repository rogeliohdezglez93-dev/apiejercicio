package com.example.apiprueba.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.apiprueba.models.LoginRequest;
import com.example.apiprueba.security.JwtService;

@RestController
public class ControllerSecurity {
	
	private JwtService jwtService;
	
	
	
	public ControllerSecurity(JwtService jwtService) {
		this.jwtService = jwtService;
	}



	@PostMapping("/login")
	public String login(@RequestBody LoginRequest request) {

	    if(request.usuario().equals("roy")
	            && request.password().equals("123")) {

	        return jwtService.generarToken(request.usuario());
	    }

	    throw new RuntimeException("Credenciales inválidas");
	}

}
