package com.senai.apisenaimusic.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.senai.apisenaimusic.entities.Artista;
import com.senai.apisenaimusic.repositories.ArtistaRepository;



@Service
public class ArtistaService {
	
	@Autowired
	private ArtistaRepository repository;
	
	public Artista salvar (Artista artista) {
		if(artista.getAnoEstreia() > 2025) {
			throw new IllegalArgumentException("O artista é ");
		}
		
		return repository.save(artista);
	}
	
	public List<Artista> listarTodos(){
		return repository.findAll();
	}
	
	public Artista buscarPorId(Long id) {
		Artista artista = repository.findById(id). orElse(null);
		
		return artista;
	}
	
	public void deletar(Long id) {
		Artista artista = buscarPorId(id);
		
		repository.delete(artista);
	}
	
	public Artista atualizar(Long id, Artista novosDados) {
		Artista existente =  repository.findById(id).get();
		existente.setNome(novosDados.getNome());
		existente.setGeneroMusical(novosDados.getGeneroMusical());
		existente.setNacionalidade(novosDados.getNacionalidade());
		existente.setAnoEstreia(novosDados.getAnoEstreia());
		return repository.save(existente);
		
	}

	
}