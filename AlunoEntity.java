package com.example.atividade.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class AlunoEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String nome;
	private String data_nasc;
	private String email;
	
	public AlunoEntity() {
		//construtor vazio
	}
	
	public AlunoEntity(String nome, String data_nasc, String email) {
		this.nome = nome;
		this.data_nasc = data_nasc;
		this.email = email;
		
	}
	
	public Long getid() {
		return id;
	}
	
	public String getnome() {
		return nome;
	}
	
	public String getdata_nasc() {
		return data_nasc;
	}
	
	public String getemail() {
		return email;
		
	}
	

}
