package Exerc4;
	
public class Exerc4Cachorro extends Exerc4Animal {

    public Exerc4Cachorro(String nome, int idade) {
        super(nome, idade);
    }

    @Override
    public void emitirSom() {
        System.out.println(nome + " late: Au au!");
    }

    @Override
    public void correr() {
    	System.out.println(nome + " corre rapidamente!");
    }
}
