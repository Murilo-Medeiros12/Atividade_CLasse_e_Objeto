package Atividades_Classe;

public class Aviao_Classe {
	String cor;
	String marca;
	int numero_acentos;
	String modelo;

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public int getNumero_acentos() {
		return numero_acentos;
	}

	public void setNumero_acentos(int numero_acentos) {
		this.numero_acentos = numero_acentos;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public String voar() {
		return ("voar");
	}
	public String pousar() {
		return ("pousar");
	}
	public int km () {
		return (250);
	}
	public String buzina() {
		return ("pii piii");
	}
	

}
