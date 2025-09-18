package builder;

import model.Bebida;

/**
 * Interfaz Builder que define los pasos necesarios para construir una bebida.
 */
public interface BebidaBuilder {
	void reset(); // Reinicia el objeto

	void construirBase(); // Define la base (agua o leche)

	void construirLeche(); // Define el tipo de leche

	void construirSabor(); // Define el sabor de la bebida

	void construirHelado(); // Define si lleva helado o no

	Bebida getBebida(); // Retorna la bebida construida
}
