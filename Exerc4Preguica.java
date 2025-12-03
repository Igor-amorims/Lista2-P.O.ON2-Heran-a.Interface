package Exerc4;

public class Exerc4Preguica extends Exerc4Animal {

    public Exerc4Preguica(String nome, int idade) {
        super(nome, idade);
    }

    @Override
    public void emitirSom() {
        System.out.println(nome + " emite um som suave");
    }

    @Override
    public void subirEmArvores() {
        System.out.println(nome + " sobe lentamente em uma árvore");
    }
}
