package Exerc7;

public class Exerc7CarroEletrico implements Exerc7Veiculo, Exerc7Eletrico {
	
    @Override
    public void acelerar() {
        System.out.println("Carro elétrico acelerando silenciosamente!");
    }

    @Override
    public void frear() {
        System.out.println("Carro elétrico freando com regeneração de energia!");
    }

    @Override
    public void carregarBateria(int porcentagem) {
        System.out.println("Carregando bateria do carro elétrico em " + porcentagem + "%.");
    }
}
