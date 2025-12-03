package Exerc2;

public class Exerc2Vendedor extends Exerc2Empregado {
	
	    private double valorVendas;
	    private int qntVendas;

	    public Exerc2Vendedor(String nome, int idade, String sexo, double salario, String matricula, double valorVendas, int qntVendas) {
	        super(nome, idade, sexo, salario, matricula);
	        this.valorVendas = valorVendas;
	        this.qntVendas = qntVendas;
	    }

	    public double getValorVendas() {
	        return valorVendas;
	    }

	    public void setValorVendas(double valorVendas) {
	        this.valorVendas = valorVendas;
	    }

	    public int getQntVendas() {
	        return qntVendas;
	    }

	    public void setQntVendas(int qntVendas) {
	        this.qntVendas = qntVendas;
	    }

	    @Override
	    public String toString() {
	        return "nome: " + getNome() +
	               ", idade: " + getIdade() +
	               ", valor das vendas: " + valorVendas +
	               ", quantidade de vendas do Vendedor: " + qntVendas;
	}

}
