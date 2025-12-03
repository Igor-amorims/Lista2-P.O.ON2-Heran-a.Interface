package Exerc7;

public class Exerc7CarroCombustao implements Exerc7Veiculo {
	
    @Override
    public void acelerar() {
        System.out.println("Carro a combustão acelerando com motor a gasolina!");
    }

    @Override
    public void frear() {
        System.out.println("Carro a combustão freando com sistema mecânico!");
    }
}
