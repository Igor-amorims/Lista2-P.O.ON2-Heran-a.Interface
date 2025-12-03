package Exerc4;

public class Exerc4Cavalo extends Exerc4Animal {

    public Exerc4Cavalo(String nome, int idade) {
        super(nome, idade);
    }

    @Override
    public void emitirSom() {
        System.out.println(nome + " relincha: Hihihi!");
    }

    @Override
    public void correr() {
        System.out.println(nome + " galopa com força!");
    }
}
