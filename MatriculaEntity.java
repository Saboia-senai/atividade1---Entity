package com.example.atividade.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class MatriculaEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private	String data;
	private String matricula;
	private String status;
	
	public MatriculaEntity() {
		//construtor vazio
	}
	
	public MatriculaEntity(String data, String matricula, String status) {
		this.data = data;
		this.status = status;
		this.matricula = matricula;
	}
	
	public Long getid() {
		return id;
	}
	public String getdata() {
		return data;
	}
	
	public String getstatus() {
		return status;
	}
	
	public String getmatricula() {
		return matricula;
		
	}
}
	
