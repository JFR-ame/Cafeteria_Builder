package builder;

import model.Bebida;
import java.util.Scanner;

/**
 * Builder concreto que construye la bebida "Bananini". Base: leche (cliente
 * elige tipo) Sabor: banano Helado: sí
 */
public class BananiniBuilder implements BebidaBuilder {
	private Bebida bebida;

	@Override
	public void reset() {
		bebida = new Bebida();
	}

	@Override
	public void construirBase() {
		bebida.setBase("Leche");
	}

	@Override
	public void construirLeche() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Ingrese tipo de leche (entera, deslactosada, almendras): ");
		String tipoLeche = sc.nextLine();
		bebida.setLeche(tipoLeche);
	}

	@Override
	public void construirSabor() {
		bebida.setSabor("Banano");
	}

	@Override
	public void construirHelado() {
		bebida.setHelado(true);
	}

	@Override
	public Bebida getBebida() {
		return bebida;
	}
}
