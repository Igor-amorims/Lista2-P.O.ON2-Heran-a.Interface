package Exerc2;

public class Exerc2Teste {

	public static void main(String[] args) {
		
		Exerc2Gerente gerente = new Exerc2Gerente("Ana Silva", 35, "F", 5000.0, "G001", "Vendas");
		Exerc2Vendedor vendedor = new Exerc2Vendedor("João Pereira", 28, "M", 3000.0, "V002", 15000.0, 50);
		Exerc2Cliente cliente = new Exerc2Cliente("Maria Oliveira", 42, "F", 1200.0, 1983);

		System.out.println("=== GERENTE ===");
		System.out.println(gerente.toString());

		System.out.println("\n=== VENDEDOR ===");
		System.out.println(vendedor.toString());

		System.out.println("\n=== CLIENTE ===");
		System.out.println(cliente.toString());
	}

}
