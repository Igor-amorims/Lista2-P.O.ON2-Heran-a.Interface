package Exerc1;

import java.util.ArrayList;

public class Exerc1Mesa {
	
	    private int numero;
	    private String cliente;
	    private ArrayList<Exerc1Pedido> pedido;

	    public Exerc1Mesa(int numero, String cliente) {
	        this.numero = numero;
	        this.cliente = cliente;
	        this.pedido = new ArrayList<>();
	    }

	    public int getNumero() {
	        return numero;
	    }

	    public String getCliente() {
	        return cliente;
	    }

	    public ArrayList<Exerc1Pedido> getPedido() {
	        return pedido;
	    }

	    public void adicionarPedido(Exerc1Pedido p) {
	        pedido.add(p);
	    }

	    public double calcularTotal() {
	        double total = 0;
	        for (Exerc1Pedido p : pedido) {
	            total += p.getValor();
	        }
	        return total;
	    }

	    @Override
	    public String toString() {
	        StringBuilder sb = new StringBuilder();
	        sb.append("Mesa ").append(numero).append(" - Cliente: ").append(cliente).append("\n");
	        sb.append("Pedidos:\n");
	        for (Exerc1Pedido p : pedido) {
	            sb.append("  - ").append(p.toString()).append("\n");
	        }
	        sb.append("Total: R$ ").append(String.format("%.2f", calcularTotal()));
	        return sb.toString();
    }
}