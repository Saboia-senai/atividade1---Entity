package com.example.atividade.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class DisciplinaEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String nome;
	private int carga_hor;
	private String descriçao;
	
	public DisciplinaEntity() {
		//construtor vazio
	}
	
	public DisciplinaEntity(String nome, int carga_hor, String descriçao) {
		this.nome = nome;
		this.carga_hor = carga_hor;
		this.descriçao = descriçao;
		
}
	public Long getid() {
		return id;
	}
	
	public String getnome() {
		return nome;
	}
	
	public int getcarga_hor() {
		return carga_hor;
	}
	
	public String getdescriçao() {
		return descriçao;
}
}
