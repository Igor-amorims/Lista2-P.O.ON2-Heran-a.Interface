package Exerc1;

import java.util.ArrayList;

public class Exerc1Restaurante {

	    private ArrayList<Exerc1Mesa> mesas;
	    private double faturamento;

	    public Exerc1Restaurante() {
	        this.mesas = new ArrayList<>();
	        this.faturamento = 0.0;
	    }

	    public void adicionarMesa(Exerc1Mesa mesa) {
	        mesas.add(mesa);
	        System.out.println("Mesa " + mesa.getNumero() + " ocupada por " + mesa.getCliente() + ".");
	    }

	    public boolean removerMesa(int numero) {
	        for (int i = 0; i < mesas.size(); i++) {
	            if (mesas.get(i).getNumero() == numero) {
	                double total = mesas.get(i).calcularTotal();
	                faturamento += total;
	                mesas.remove(i);
	                System.out.println("Mesa " + numero + " fechada. Conta: R$ " + String.format("%.2f", total));
	                return true;
	            }
	        }
	        System.out.println("Mesa " + numero + " não encontrada.");
	        return false;
	    }

	    public Exerc1Mesa encontrarMesa(int numero) {
	        for (Exerc1Mesa mesa : mesas) {
	            if (mesa.getNumero() == numero) {
	                return mesa;
	            }
	        }
	        return null;
	    }

	    public void adicionarPedido(int numeroMesa, Exerc1Pedido pedido) {
	        Exerc1Mesa mesa = encontrarMesa(numeroMesa);
	        if (mesa != null) {
	            mesa.adicionarPedido(pedido);
	            System.out.println("Pedido adicionado à mesa " + numeroMesa + ".");
	        } else {
	            System.out.println("Mesa " + numeroMesa + " não está ocupada.");
	        }
	    }

	    public void listarMesasOcupadas() {
	        if (mesas.isEmpty()) {
	            System.out.println("Nenhuma mesa ocupada.");
	        } else {
	            System.out.println("\n=== Mesas Ocupadas ===");
	            for (Exerc1Mesa mesa : mesas) {
	                System.out.println(mesa.toString());
	                System.out.println("----------------------");
	            }
	        }
	    }

	    public double getFaturamento() {
	        return faturamento;
	    }
	}