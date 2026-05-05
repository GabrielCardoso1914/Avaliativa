package com.controledeclientes.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.controledeclientes.entity.Produtos;
import com.controledeclientes.service.ProdutosService;

@RestController
@RequestMapping("/produtos")
public class ProdutosController {

	@Autowired
	private ProdutosService service;

	// listar todos
	@GetMapping
	public List<Produtos> listar() {
		return service.listar();
	}

	// buscar por id
	@GetMapping("/{id}")
	public Optional<Produtos> buscar(@PathVariable Long id) {
		return service.buscarPorId(id);
	}

	// cadastrar produto
	@PostMapping
	public Produtos salvar(@RequestBody Produtos produto) {
		return service.salvar(produto);
	}

	// deletar produto
	@DeleteMapping("/{id}")
	public void deletar(@PathVariable Long id) {
		service.deletar(id);
	}
}