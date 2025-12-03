package Exerc6;

import java.util.ArrayList;

public class Exerc6Principal {
			
	public static void main(String[] args) {
		    	
		ArrayList<Exerc6Pagamento> pagamentos = new ArrayList<>();

		pagamentos.add(new Exerc6PagamentoCartaoCredito());
		pagamentos.add(new Exerc6PagamentoBoleto());
		pagamentos.add(new Exerc6PagamentoCartaoCredito());
		pagamentos.add(new Exerc6PagamentoBoleto());

		double[] valores = {150.75, 300.00, 99.90, 500.25};

		for (int i = 0; i < pagamentos.size(); i++) {
			pagamentos.get(i).processar(valores[i]);
		}
	}
}
