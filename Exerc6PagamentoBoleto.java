package Exerc6;

public class Exerc6PagamentoBoleto implements Exerc6Pagamento {
	@Override
	public void processar(double valor) {
		System.out.printf("Boleto sendo gerado para o valor de R$ %.2f%n", valor);
	}
}
