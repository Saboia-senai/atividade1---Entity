package javaEntity;

public class Disciplina {
		private String nome;
		private int carga_hor;
		private String descriçao;
		
		
		public Disciplina(String nome, int carga_hor, String descriçao) {
			this.nome = nome;
			this.carga_hor = carga_hor;
			this.descriçao = descriçao;
			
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



