package Atividades_Classe;

public class Animal_Objeto {

	public static void main(String[] args) {
		Animal_Classe animal1 = new Animal_Classe();
		Animal_Classe animal2 = new Animal_Classe();
		Animal_Classe animal3 = new Animal_Classe();
		Animal_Classe animal4 = new Animal_Classe();
		Animal_Classe animal5 = new Animal_Classe();
		
		animal1.setNome ("Bernabet");
		animal1.setCor("Preto");
		animal1.setEspecie("Vaca Leiteira");
		animal1.setPernas(4);
		
		animal2.setNome("Lip");
		animal2.setCor("Marrom");
		animal2.setEspecie("Cachorro Domestico");
		animal2.setPernas(4);
		
		animal3.setNome("Send");
		animal3.setCor("Marrom");
		animal3.setEspecie("Coelho do Mato");
		animal3.setPernas(4);
		
		animal4.setNome("Heudora");
		animal4.setCor("Branca");
		animal4.setEspecie("Galinha");
		animal4.setPernas(2);
		
		animal5.setNome("Furmiga");
		animal5.setCor("Marrom Claro");
		animal5.setEspecie("Cabra Leiteira");
		animal5.setPernas(4);
		
		System.out.println("-------Animal 1--------");
		System.out.println("Meu nome é: "+animal1.getNome());
		System.out.println(animal1.getCor());
		System.out.println(animal1.getEspecie());
		System.out.println("Tenho "+animal1.getPernas() + " patas");
		System.out.println(animal1.leite());
		
		System.out.println("-------Animal 2--------");
		System.out.println("Meu nome é : " + animal2.getNome());
		System.out.println(animal2.getCor());
		System.out.println(animal2.getEspecie());
		System.out.println("Tenho "+animal2.getPernas()+" pernas");
		System.out.println(animal2.som());
		
		System.out.println("-------Animal 3--------");
		System.out.println("Meu nome é : " +animal3.getNome());
		System.out.println(animal3.getCor());
		System.out.println(animal3.getEspecie());
		System.out.println("Tenho "+animal3.getPernas() + " pernas");
		System.out.println(animal3.pulo());
		
		System.out.println("-------Animal 4--------");
		System.out.println("Meu nome é :" +animal4.getNome());
		System.out.println(animal4.getCor());
		System.out.println(animal4.getEspecie());
		System.out.println("Tenho "+animal4.getPernas()+" pernas");
		System.out.println(animal4.ovo());
		
		System.out.println("-------Animal 5--------");
		System.out.println("Meu nome é : "+animal5.getNome());
		System.out.println(animal5.getCor());
		System.out.println(animal5.getEspecie());
		System.out.println("Tenho "+animal5.getPernas()+" patas");
		System.out.println(animal5.berro());
	}

}
