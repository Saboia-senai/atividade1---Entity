package com.example.atividade.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class EnderecoEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String rua;
	private int numero;
	private String bairro;
	private String cidade;
	
	public EnderecoEntity() {
		//construtor vazio
	}
	
	public EnderecoEntity(String rua, int numero, String bairro, String cidade) {
		this.rua = rua;
		this.numero = numero;
		this.bairro = bairro;
		this.cidade = cidade;
	}
	
	public Long getid() {
		return id;
	}
	
	public String getrua() {
		return rua;
	}
	
	public int getnumero() {
		return numero;
	}
	
	public String getbairro() {
		return bairro;
}
	public String getcidade() {
		return cidade;
}
}
	
}
