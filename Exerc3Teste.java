package Exerc3;

import java.util.ArrayList;

public class Exerc3Teste {

	public static void main(String[] args) {

		ArrayList<Exerc3Forma> formas = new ArrayList<>();
	
		formas.add(new Exerc3Retangulo(4.0f, 6.0f));
		formas.add(new Exerc3Circulo(3.0f));
		formas.add(new Exerc3Quadrado(5.0f));
		formas.add(new Exerc3Retangulo(2.5f, 7.0f));
		formas.add(new Exerc3Circulo(2.0f));
		formas.add(new Exerc3Quadrado(3.5f));

		for (Exerc3Forma forma : formas) {
			System.out.println("Área: " + forma.calcularArea() +" | Perímetro: " + forma.calcularPerimetro());
		}
	}
}
