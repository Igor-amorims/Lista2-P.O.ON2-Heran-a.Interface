package Exerc2;
	
	public class Exerc2Empregado extends Exerc2Pessoa {
		
	    private double salario;
	    private String matricula;

	    public Exerc2Empregado(String nome, int idade, String sexo, double salario, String matricula) {
	        super(nome, idade, sexo);
	        this.salario = salario;
	        this.matricula = matricula;
	    }

	    public double getSalario() {
	        return salario;
	    }

	    public void setSalario(double salario) {
	        this.salario = salario;
	    }

	    public String getMatricula() {
	        return matricula;
	    }

	    public void setMatricula(String matricula) {
	        this.matricula = matricula;
	    }

	    public double valorInss() {
	        return salario * 0.11; // 11%
	    }

	    @Override
	    public String toString() {
	        return "nome: " + getNome() +
	               ", idade: " + getIdade() +
	               ", matricula: " + matricula +
	               ", nome da gerência: " + (this instanceof Exerc2Gerente ? ((Exerc2Gerente)this).getNomeGerencia() : "N/A") +
	               ", valor do INSS do Gerente: " + (this instanceof Exerc2Gerente ? ((Exerc2Gerente)this).valorInss() : "N/A");
    }
}
