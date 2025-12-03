package Exerc7;

import java.util.ArrayList;

public class Exerc7Principal {
	
    public static void main(String[] args) {

    	ArrayList<Exerc7Veiculo> veiculos = new ArrayList<>();

        veiculos.add(new Exerc7CarroCombustao());
        veiculos.add(new Exerc7CarroEletrico());
        veiculos.add(new Exerc7CarroCombustao());
        veiculos.add(new Exerc7CarroEletrico());

        for (Exerc7Veiculo veiculo : veiculos) {
            veiculo.acelerar();
            veiculo.frear();

            if (veiculo instanceof Exerc7CarroEletrico) {
                Exerc7Eletrico eletrico = (Exerc7Eletrico) veiculo;
                eletrico.carregarBateria(50);
            }

            System.out.println();
        }
    }
}
