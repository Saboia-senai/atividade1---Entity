package com.example.atividade.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class TurmaEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private int codigo;
	private String periodo;
	private int ano;
	
	public TurmaEntity() {
		//contrutor vazio
	}
	
	public TurmaEntity(int codigo, String periodo, int ano) {	
		this.codigo = codigo;
		this.periodo = periodo;
		this.ano = ano;
	}
	
	 	public Long getid() {
	 		return id;
	 		
	 	}
		public int getcodigo() {
			return codigo;
		}
		
		public int getano() {
			return ano;
		}
		
		public String getperiodo() {
			return periodo;
		}
}