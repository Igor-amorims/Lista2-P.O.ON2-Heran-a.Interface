package Exerc4;

public class Exerc4Teste {

	public static void main(String[] args) {

		Exerc4Animal cachorro = new Exerc4Cachorro("Au Au", 4);
		Exerc4Animal cavalo = new Exerc4Cavalo("Hihihi", 7);
		Exerc4Animal preguica = new Exerc4Preguica("Sshhh", 2);

		System.out.println("Emitindo sons");
		cachorro.emitirSom();
		cavalo.emitirSom();
		preguica.emitirSom();

		Exerc4Veterinario vet = new Exerc4Veterinario();
		vet.examinar(cachorro);
		vet.examinar(cavalo);
		vet.examinar(preguica);

		Exerc4Zoologico zoo = new Exerc4Zoologico();
		zoo.percorrerJaulas();
	}
}
