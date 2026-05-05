package com.controledeclientes.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.controledeclientes.entity.Login;

public interface LoginRepository extends JpaRepository<Login, Long> {
	Optional<Login> findByUsernameAndPassword(String username, String password);
	
}
