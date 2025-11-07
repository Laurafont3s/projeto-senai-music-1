package com.senai.apisenaimusic.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.senai.apisenaimusic.entities.Artista;


public interface ArtistaRepository extends JpaRepository<Artista,Long>{
}
