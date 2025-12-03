package Exerc2;
	
public class Exerc2Gerente extends Exerc2Empregado {
	
	    private String nomeGerencia;

	    public Exerc2Gerente(String nome, int idade, String sexo, double salario, String matricula, String nomeGerencia) {
	        super(nome, idade, sexo, salario, matricula);
	        this.nomeGerencia = nomeGerencia;
	    }

	    public String getNomeGerencia() {
	        return nomeGerencia;
	    }

	    public void setNomeGerencia(String nomeGerencia) {
	        this.nomeGerencia = nomeGerencia;
	    }

	    @Override
	    public String toString() {
	        return "nome: " + getNome() +
	               ", idade: " + getIdade() +
	               ", matricula: " + getMatricula() +
	               ", nome da gerência: " + nomeGerencia +
	               ", valor do INSS do Gerente: " + valorInss();
    }
}
