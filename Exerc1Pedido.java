package Exerc1;

public class Exerc1Pedido {

	    private String nome;
	    private double valor;

	    public Exerc1Pedido(String nome, double valor) {
	        this.nome = nome;
	        this.valor = valor;
	    }

	    public String getNome() {
	        return nome;
	    }

	    public double getValor() {
	        return valor;
	    }

	    @Override
	    public String toString() {
	        return String.format("%s - R$ %.2f", nome, valor);
	    }
	}