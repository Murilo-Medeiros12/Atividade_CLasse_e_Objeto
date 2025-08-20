package Atividades_Classe;

public class Aviao_Objeto {

	public static void main(String[] args) {
		Aviao_Classe aviao1 = new Aviao_Classe();
		Aviao_Classe aviao2 = new Aviao_Classe();
		Aviao_Classe aviao3 =  new Aviao_Classe();
		Aviao_Classe aviao4 = new Aviao_Classe();
		
		aviao1.setCor("Branco");
		aviao1.setMarca("Gol");
		aviao1.setNumero_acentos(165);
		aviao1.setModelo("Airbus A380");
		
		aviao2.setCor ("Preto");
		aviao2.setMarca("Azul");
		aviao2.setNumero_acentos(60);
		aviao2.setModelo("Boeing 747");
		
		aviao3.setCor("Verde");
		aviao3.setMarca("Pain");
		aviao3.setNumero_acentos(190);
		aviao3.setModelo("Airbus A350:");
		
		aviao4.setCor("Amarelo");
		aviao4.setMarca("Vapas");
		aviao4.setNumero_acentos(2000);
		aviao4.setModelo("Comercial");
		
		System.out.println("-------Avião1-----");
		System.out.println(aviao1.getCor());
		System.out.println(aviao1.getMarca());
		System.out.println(aviao1.getNumero_acentos());
		System.out.println(aviao1.getModelo());
		System.out.println(aviao1.km());
		
		System.out.println("-------Avião2-----");
		System.out.println(aviao2.getCor());
		System.out.println(aviao2.getMarca());
		System.out.println(aviao2.getNumero_acentos());
		System.out.println(aviao2.getModelo());
		System.out.println(aviao2.voar());
		
		System.out.println("-------Avião3-----");
		System.out.println(aviao3.getCor());
		System.out.println(aviao3.getMarca());
		System.out.println(aviao3.getNumero_acentos());
		System.out.println(aviao3.getModelo());
		System.out.println(aviao3.pousar());
		
		System.out.println("-------Avião4-----");
		System.out.println(aviao4.getCor());
		System.out.println(aviao4.getMarca());
		System.out.println(aviao4.getNumero_acentos());
		System.out.println(aviao4.getModelo());
		System.out.println(aviao4.buzina());

	}

}
