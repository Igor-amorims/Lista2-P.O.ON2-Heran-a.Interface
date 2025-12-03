package Exerc4;
	
public abstract class Exerc4Animal {
	protected String nome;
	protected int idade;
	
	public Exerc4Animal(String nome, int idade) {
		this.nome = nome;
		this.idade = idade;
    }

	public abstract void emitirSom();

	public void correr() {
		System.out.println(nome + " está correndo!");
    }

	public void subirEmArvores() {
		System.out.println(nome + " não sabe subir em árvores.");
    }

	public String getNome() {
		return nome;
    }

	public int getIdade() {
		return idade;
    }
}
