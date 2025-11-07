package com.senai.apisenaimusic.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.senai.apisenaimusic.entities.Album;
import com.senai.apisenaimusic.repositories.AlbumRepository;

@Service
public class AlbumService {
	
	@Autowired
	private AlbumRepository repository;
	
	public Album salvar (Album album) {
		if(album.getAnoLancamento() > 2025) {
			throw new IllegalArgumentException("O album é ");
		}
		
		return repository.save(album);
	}
	
	public List<Album> listarTodos(){
		return repository.findAll();
	}
	
	public Album buscarPorId(Long id) {
		Album album = repository.findById(id). orElse(null);
		
		return album;
	}
	
	public void deletar(Long id) {
		Album album = buscarPorId(id);
		
		repository.delete(album);
	}
	
	public Album  atualizar(Long id, Album novosDados) {
		Album  existente =  repository.findById(id).get();
		existente.setTitulo(novosDados.getTitulo());
		existente.setGenero(novosDados.getGenero());
		existente.setQtdMusicas(novosDados.getQtdMusicas());
		existente.setAnoLancamento(novosDados.getAnoLancamento());
		return repository.save(existente);
		
	}

	
}