package com.senai.apisenaimusic.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.senai.apisenaimusic.entities.Musica;
import com.senai.apisenaimusic.repositories.MusicaRepository;

@Service
public class MusicaService {

	
		@Autowired
		private MusicaRepository repository;
		
		public Musica salvar (Musica musica) {
			if(musica.getAnoLancamento() > 2025) {
				throw new IllegalArgumentException("A música é ");
			}
			
			return repository.save(musica);
		}
		
		public List<Musica> listarTodos(){
			return repository.findAll();
		}
		
		public Musica buscarPorId(Long id) {
			Musica musica = repository.findById(id). orElse(null);
			
			return musica;
		}
		
		public void deletar(Long id) {
			Musica musica = buscarPorId(id);
			
			repository.delete(musica);
		}
		
		public Musica atualizar(Long id, Musica novosDados) {
			Musica existente =  repository.findById(id).get();
			existente.setTitulo(novosDados.getTitulo());
			existente.setGenero(novosDados.getGenero());
			existente.setDuracao(novosDados.getDuracao());
			existente.setAnoLancamento(novosDados.getAnoLancamento());
			return repository.save(existente);
			
		}

}


