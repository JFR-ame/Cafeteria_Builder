package builder;

import model.Bebida;

/**
 * Builder concreto que construye la bebida "Frezzberry". Base: agua Sabor:
 * arándano Helado: no
 */
public class FrezzberryBuilder implements BebidaBuilder {
	private Bebida bebida;

	@Override
	public void reset() {
		bebida = new Bebida();
	}

	public void construirBase() {
		bebida.setBase("Agua");
	}

	public void construirLeche() {
		bebida.setLeche("N/A"); // No aplica
	}

	public void construirSabor() {
		bebida.setSabor("Arándano");
	}

	public void construirHelado() {
		bebida.setHelado(false);
	}

	public Bebida getBebida() {
		return bebida;
	}
}
