package javaEntity;

public class Endereco {
	
		private String rua;
		private int numero;
		private String bairro;
		private String cidade;
		
		
		public Endereco(String rua, int numero, String bairro, String cidade) {
			this.rua = rua;
			this.numero = numero;
			this.bairro = bairro;
			this.cidade = cidade;
			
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




