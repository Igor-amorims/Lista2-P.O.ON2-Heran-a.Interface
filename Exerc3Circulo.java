package Exerc3;
	
public class Exerc3Circulo extends Exerc3Forma {
	
	private float raio;
	
	public Exerc3Circulo(float raio) {
		this.raio = raio;
    }

	@Override
	public float calcularArea() {
		return (float) (Math.PI * raio * raio);
    }

	@Override
	public float calcularPerimetro() {
		return (float) (2 * Math.PI * raio);
    }

	public float getRaio() {
		return raio;
    }
}
