package javaEntity;

public class Turma {

	private int codigo;
	private String periodo;
	private int ano;
	
	public Turma(int codigo, String periodo, int ano) {	
	this.codigo = codigo;
	this.periodo = periodo;
	this.ano = ano;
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