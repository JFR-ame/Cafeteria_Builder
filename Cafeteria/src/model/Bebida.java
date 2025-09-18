package model;

/**
 * Clase que representa una bebida personalizada. Contiene atributos para base,
 * leche, sabor y si lleva helado.
 */
public class Bebida {
	private String base;
	private String leche;
	private String sabor;
	private boolean helado;

	// Setters de cada atributo
	public void setBase(String base) {
		this.base = base;
	}

	public void setLeche(String leche) {
		this.leche = leche;
	}

	public void setSabor(String sabor) {
		this.sabor = sabor;
	}

	public void setHelado(boolean helado) {
		this.helado = helado;
	}

	// Representación de la bebida final
	@Override
	public String toString() {
		return "Bebida {" + "base='" + base + '\'' + ", leche='" + leche + '\'' + ", sabor='" + sabor + '\''
				+ ", helado=" + (helado ? "Sí" : "No") + '}';
	}
}
