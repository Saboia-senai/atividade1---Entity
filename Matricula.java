package javaEntity;

public class Matricula {

	private	String data;
	private String matricula;
	private String status;
	
	public Matricula(String data, String matricula, String status) {
		this.data = data;
		this.status = status;
		this.matricula = matricula;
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
