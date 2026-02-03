package javaEntity;

public class Aluno {

	private String nome;
	private String data_nasc;
	private String email;
	
	
	public Aluno(String nome, String data_nasc, String email) {
		this.nome = nome;
		this.data_nasc = data_nasc;
		this.email = email;
		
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
