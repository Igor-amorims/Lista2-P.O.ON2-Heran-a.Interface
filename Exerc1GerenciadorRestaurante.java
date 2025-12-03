package Exerc1;

import java.util.ArrayList;
import java.util.Scanner;

public class Exerc1GerenciadorRestaurante {

	public static void main(String[] args) {
		
		
		Scanner scanner = new Scanner(System.in);
		Exerc1Restaurante restaurante = new Exerc1Restaurante();
		int opcao;

		do {
			System.out.println("\n=== MENU DO RESTAURANTE ===");
			System.out.println("1. Ocupar uma nova mesa");
			System.out.println("2. Adicionar pedido a uma mesa");
			System.out.println("3. Fechar uma mesa (cliente sai)");
			System.out.println("4. Listar mesas ocupadas");
			System.out.println("0. Sair do programa");
			System.out.print("Escolha uma opção: ");
			opcao = scanner.nextInt();
			scanner.nextLine(); // Consumir a quebra de linha
			
			switch (opcao) {
			case 1:
				System.out.print("Número da mesa: ");
				int numMesa = scanner.nextInt();
				scanner.nextLine(); // Consumir quebra de linha
				System.out.print("Nome do cliente: ");
				String nomeCliente = scanner.nextLine();
				Exerc1Mesa novaMesa = new Exerc1Mesa(numMesa, nomeCliente);
				restaurante.adicionarMesa(novaMesa);
				break;

			case 2:
				System.out.print("Número da mesa para adicionar pedido: ");
				int mesaPedido = scanner.nextInt();
				scanner.nextLine();
				System.out.print("Nome do produto: ");
				String nomeProduto = scanner.nextLine();
				System.out.print("Valor do produto: ");
				double valorProduto = scanner.nextDouble();
				Exerc1Pedido novoPedido = new Exerc1Pedido(nomeProduto, valorProduto);
				restaurante.adicionarPedido(mesaPedido, novoPedido);
				break;
				
			case 3:
				System.out.print("Número da mesa a ser fechada: ");
				int mesaFechar = scanner.nextInt();
				restaurante.removerMesa(mesaFechar);
				break;
				
			case 4:
				restaurante.listarMesasOcupadas();
				break;
				
			case 0:
				System.out.println("\nEncerrando o sistema...");
				System.out.println("Faturamento do dia: R$ " + String.format("%.2f", restaurante.getFaturamento()));
				break;
				
			default:
				System.out.println("Opção inválida. Tente novamente.");
				}
			
		} while (opcao != 0);
			
		scanner.close();
	}
}
