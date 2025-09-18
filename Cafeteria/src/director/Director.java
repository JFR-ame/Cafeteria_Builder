package director;

import builder.BebidaBuilder;
import model.Bebida;

/**
 * Clase Director: se encarga de controlar el proceso de construcción de las
 * bebidas.
 */
public class Director {
	private BebidaBuilder builder;

	// Permite asignar el Builder concreto
	public void setBuilder(BebidaBuilder builder) {
		this.builder = builder;
	}

	// Construye la bebida siguiendo los pasos
	public Bebida construirBebida() {
		builder.reset();
		builder.construirBase();
		builder.construirLeche();
		builder.construirSabor();
		builder.construirHelado();
		return builder.getBebida();
	}
}
