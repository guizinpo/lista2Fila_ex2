package controller;
import br.edu.fateczl.fila.Fila;
import model.cliente;

public class atacadoController {
	public atacadoController() {
		super();
	}
	
	public void caixa (Fila<cliente> fila) {
		cliente cliente = new cliente();
		
		while (!fila.isEmpty()) {
			try {
				cliente = fila.remove();
				float valorTotal = cliente.getQuantidadePecas() * cliente.getValorPecas();
				System.out.println("O " + cliente.getNome() + " comprou mercadorias no valor total de R$" + String.format("%.2f", valorTotal));
			} catch (Exception e) {
				System.out.println(e.getMessage());
			}	
		}
	}
}
