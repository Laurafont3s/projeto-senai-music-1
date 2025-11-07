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
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "tb_artista")
public class Artista {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message ="O nome é obrigatório")
	@Size(min =3, max = 100, message = "O nome deve ter entre 3 a 100 caracteres")
	@Column(name = "nome_artista")
	private String nome;
	
	@NotBlank(message = "O genero é obrigátorio")
	@Size(min = 1, max = 100, message = "O nome deve ter entre 1 a 100 caracteres")
	@Column(name = "genero_musical")
	private String generoMusical;
	
	@NotBlank(message = "A nacionalidade é obrigatoria")
	@Column(name = "nacionalidade_artista")
	private  String nacionalidade;
	
	@Min(value = 1950, message = "O ano de estreia não pode ser antes de 1950")
	@Max(value = 2025, message = "O ano de estreia não pode ser depois de 2025")
	@Column(name = "ano_estreia")
	private int anoEstreia;
	
	public Artista() {
		
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getGeneroMusical() {
		return generoMusical;
	}

	public void setGeneroMusical(String generoMusical) {
		this.generoMusical = generoMusical;
	}

	public String getNacionalidade() {
		return nacionalidade;
	}

	public void setNacionalidade(String nacionalidade) {
		this.nacionalidade = nacionalidade;
	}

	public int getAnoEstreia() {
		return anoEstreia;
	}

	public void setAnoEstreia(int anoEstreia) {
		this.anoEstreia = anoEstreia;
	}
	
	
	

}
