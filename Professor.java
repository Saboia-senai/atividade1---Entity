package javaEntity;

public class Professor {

	private String nome;
	private String especialidade;
	private String email;
	
	public Professor(String nome, String especialidade, String email) {
		this.nome = nome;
		this.especialidade = especialidade;
		this.email = email;
		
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
