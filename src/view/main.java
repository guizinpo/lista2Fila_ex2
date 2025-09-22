package view;
import br.edu.fateczl.fila.Fila;
import controller.atacadoController;
import model.cliente;

public class main {
	public static void main(String[] args) {
		Fila<cliente> fila = new Fila<cliente>();
		atacadoController n = new atacadoController();

		for (int i = 0; i < 20; i++) {
			cliente cliente = new cliente("Cliente" + (i + 1), (int) ((Math.random() * 31) + 20),
					(float) ((Math.random() * 96) + 5));
			fila.insert(cliente);
		}
		
		n.caixa(fila);
	}
}
