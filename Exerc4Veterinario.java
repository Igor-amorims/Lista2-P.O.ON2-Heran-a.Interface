package Exerc4;

public class Exerc4Veterinario {
    public void examinar(Exerc4Animal animal) {
        System.out.println("\n--- Examinando " + animal.getNome() + " ---");
        animal.emitirSom();
        if (animal instanceof Exerc4Cachorro || animal instanceof Exerc4Cavalo) {
            animal.correr();
        } else if (animal instanceof Exerc4Preguica) {
            ((Exerc4Preguica) animal).subirEmArvores();
        }
    }
}
