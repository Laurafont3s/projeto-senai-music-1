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

import com.senai.apisenaimusic.entities.Album;
import com.senai.apisenaimusic.services.AlbumService;

@RestController
@RequestMapping("/album")
public class AlbumController {
	
	@Autowired
	private AlbumService service;
	
	@PostMapping
	public Album  cadastrar(@RequestBody Album album ) {
		return service.salvar(album );
	}
	
	@GetMapping
	public List<Album>listar(){
		return service.listarTodos();
	}
	
	@GetMapping("/{id}")
	public Album buscarPorId(@PathVariable Long id) {
		return service.buscarPorId(id);
	}
	
	@DeleteMapping("/{id}")
	public String deletar(@PathVariable Long id) {
		service.deletar(id);
		return "O album  com ID" + id +" foi deletado.";
	}
	
	public Album atualizar(@PathVariable Long id, @RequestBody Album album ) {
		return service.atualizar(id, album );
	}

}
