package com.example.jwtspringboot.JWTSpringboot.service;

import com.example.jwtspringboot.JWTSpringboot.DTO.LoginDTO;

public interface AuthService {
	
	String login (LoginDTO loginDTO);

}
