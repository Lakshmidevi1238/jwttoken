package com.example.jwtspringboot.JWTSpringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.jwtspringboot.JWTSpringboot.entity.Role;

public interface RoleRepository extends JpaRepository <Role, Long>{
	Role findByName(String name);
}
