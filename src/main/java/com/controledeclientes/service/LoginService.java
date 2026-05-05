package com.controledeclientes.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.controledeclientes.entity.Login;
import com.controledeclientes.repository.LoginRepository;

@Service
public class LoginService {

	@Autowired
	private LoginRepository repository;

	public Optional<Login> login(String username, String password) {
		return repository.findByUsernameAndPassword(username, password);
	}

	public Login salvar(Login login) {
		return repository.save(login);
	}
}
