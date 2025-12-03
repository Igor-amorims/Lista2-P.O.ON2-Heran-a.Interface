package Exerc2;

public class Exerc2Cliente extends Exerc2Pessoa {
	
	    private double valorDivida;
	    private int anoNascim;

	    public Exerc2Cliente(String nome, int idade, String sexo, double valorDivida, int anoNascim) {
	        super(nome, idade, sexo);
	        this.valorDivida = valorDivida;
	        this.anoNascim = anoNascim;
	    }

	    public double getValorDivida() {
	        return valorDivida;
	    }

	    public void setValorDivida(double valorDivida) {
	        this.valorDivida = valorDivida;
	    }

	    public int getAnoNascim() {
	        return anoNascim;
	    }

	    public void setAnoNascim(int anoNascim) {
	        this.anoNascim = anoNascim;
	    }

	    @Override
	    public String toString() {
	        return "nome: " + getNome() +
	               ", idade: " + getIdade() +
	               ", sexo: " + getSexo() +
	               ", valor da dívida: " + valorDivida +
	               ", ano de nascimento do Cliente: " + anoNascim;
	}
}
