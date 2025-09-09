package com.example.jwtspringboot.JWTSpringboot.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.jwtspringboot.JWTSpringboot.entity.Role;
import com.example.jwtspringboot.JWTSpringboot.entity.User;

public interface UserRepository extends JpaRepository <User, Long>{
	
	
	
	Optional<User> findByUsernameOrEmail(String username, String email);

}
