package Exerc3;
		
public class Exerc3Retangulo extends Exerc3Forma {
	
    protected float lado;
    protected float altura;

    public Exerc3Retangulo(float lado, float altura) {
    	
        this.lado = lado;
        this.altura = altura;
    }

    @Override
    public float calcularArea() {
        return lado * altura;
    }

    @Override
    public float calcularPerimetro() {
        return 2 * (lado + altura);
    }

    public float getLado() {
        return lado;
    }

    public float getAltura() {
    	return altura;
    }
}