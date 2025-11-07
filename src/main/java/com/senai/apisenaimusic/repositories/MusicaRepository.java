package com.senai.apisenaimusic.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.senai.apisenaimusic.entities.Musica;

public interface MusicaRepository extends JpaRepository<Musica,Long>{
}

