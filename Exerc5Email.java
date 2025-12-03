package Exerc5;

public class Exerc5Email implements Exerc5Mensagem {
    @Override
    public void enviar(String texto) {
        System.out.println("Enviando e-mail: " + texto);
    }
}
