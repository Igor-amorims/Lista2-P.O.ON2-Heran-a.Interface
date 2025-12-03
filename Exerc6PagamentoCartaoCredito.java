package Exerc6;

public class Exerc6PagamentoCartaoCredito implements Exerc6Pagamento {
	
	@Override
	public void processar(double valor) {
		System.out.printf("Pagamento sendo processado no cartão de crédito. Valor: R$ %.2f%n", valor);
	}
}
