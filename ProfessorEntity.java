package com.example.atividade.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ProfessorEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String especialidade;
	private String nome;
	private String email;
	
	public ProfessorEntity() {
		//construtor vazio
	}
	
	public ProfessorEntity(String nome, String especialidade, String email) {
		this.nome = nome;
		this.especialidade = especialidade;
		this.email = email;
		
}
	public Long getid() {
		return id;
	}
	
	public String getnome() {
		return nome;
	}
	
	public String getespecialidade() {
		return especialidade;
	}
	
	public String getemail() {
		return email;
}
}

