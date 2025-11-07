package com.senai.apisenaimusic.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.senai.apisenaimusic.entities.Artista;
import com.senai.apisenaimusic.services.ArtistaService;

@RestController
@RequestMapping("/artista")
public class ArtistaController {
	
	@Autowired
	private ArtistaService service;
	
	@PostMapping
	public Artista  cadastrar(@RequestBody Artista artista ) {
		return service.salvar(artista );
	}
	
	@GetMapping
	public List<Artista >listar(){
		return service.listarTodos();
	}
	
	@GetMapping("/{id}")
	public Artista buscarPorId(@PathVariable Long id) {
		return service.buscarPorId(id);
	}
	
	@DeleteMapping("/{id}")
	public String deletar(@PathVariable Long id) {
		service.deletar(id);
		return "O artista com ID" + id +" foi deletado.";
	}
	
	public Artista atualizar(@PathVariable Long id, @RequestBody Artista artista ) {
		return service.atualizar(id, artista );
	}

}
