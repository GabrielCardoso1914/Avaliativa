package com.controledeclientes.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.controledeclientes.entity.Login;
import com.controledeclientes.service.LoginService;

@RestController
@RequestMapping("/users")
public class LoginController {

	@Autowired
	private LoginService service;

	// cadastrar usuário
	@PostMapping
	public Login salvar(@RequestBody Login login) {
		return service.salvar(login);
	}

	@PostMapping("/login")
	public String login(@RequestBody Login login) {

		Optional<Login> user = service.login(login.getUsername(), login.getPassword());

		if (user.isPresent()) {
			return "Login realizado com sucesso!";
		}

		return "Usuário ou senha inválidos!";
	}
}
