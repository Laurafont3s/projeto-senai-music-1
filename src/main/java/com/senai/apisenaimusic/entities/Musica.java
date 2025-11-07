package com.senai.apisenaimusic.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "tb_musica")
public class Musica {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id ;
	
	@NotBlank(message = "O título é obrigatório")
    @Size(min = 1, max = 100, message =  "O título deve ter entre 1 a 100 caracteres")
	@Column(name = "titulo_musica")
	private String titulo;
	
	@NotBlank(message = "O genero é obrigatório")
	@Size(min = 1, max = 100, message = " O genero de ter entre 1 a 100 caracteres")
	@Column(name = "genero_musica")
	private String genero;
	
	@Positive(message = "O limite de duração chegou ao limite")
	@Min(value = 100, message = "O limte de duração é até 100 minutos ")
	@Column(name = "duracao_musica")
	private double duracao;
	
	@Min(value = 1950, message = "O ano de lançamento não pode ser antes de 1950")
	@Max(value = 2025, message = "O ano de lançamento não pode ser depois de 2025")
	@Column(name = "ano_lancamento")
	private int anoLancamento;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public double getDuracao() {
		return duracao;
	}

	public void setDuracao(double duracao) {
		this.duracao = duracao;
	}

	public int getAnoLancamento() {
		return anoLancamento;
	}

	public void setAnoLancamento(int anoLancamento) {
		this.anoLancamento = anoLancamento;
	}
}
