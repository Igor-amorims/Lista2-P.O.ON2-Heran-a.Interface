package Exerc4;

public class Exerc4Zoologico {
    private Exerc4Animal[] jaulas;

    public Exerc4Zoologico() {
        this.jaulas = new Exerc4Animal[10];
        jaulas[0] = new Exerc4Cachorro("Rex", 5);
        jaulas[1] = new Exerc4Cavalo("Thunder", 8);
        jaulas[2] = new Exerc4Preguica("Lento", 3);
        jaulas[3] = new Exerc4Cachorro("Lulu", 2);
        jaulas[4] = new Exerc4Cavalo("Storm", 6);
        jaulas[5] = new Exerc4Preguica("Sloth", 4);
        jaulas[6] = new Exerc4Cachorro("Bolt", 7);
        jaulas[7] = new Exerc4Cavalo("Dusty", 10);
        jaulas[8] = new Exerc4Preguica("Turtle", 5);
        jaulas[9] = new Exerc4Cachorro("Max", 3);
    }

    public void percorrerJaulas() {
        System.out.println("\n=== Percorrendo as jaulas do zoológico ===");
        for (int i = 0; i < jaulas.length; i++) {
            System.out.println("\nJaula " + (i+1) + ":");
            Exerc4Animal animal = jaulas[i];
            animal.emitirSom();
            if (animal instanceof Exerc4Cachorro || animal instanceof Exerc4Cavalo) {
                animal.correr();
            } else if (animal instanceof Exerc4Preguica) {
                ((Exerc4Preguica) animal).subirEmArvores();
            }
        }
    }
}