package builder;

import model.Bebida;
import java.util.Scanner;

/**
 * Builder concreto que construye la bebida "ChocoTin". Base: leche (cliente
 * elige tipo) Sabor: chocolate Helado: sí
 */
public class ChocoTinBuilder implements BebidaBuilder {
	private Bebida bebida;

	
	public void reset() {
		bebida = new Bebida();
	}

	
	public void construirBase() {
		bebida.setBase("Leche");
	}

	
	public void construirLeche() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Ingrese tipo de leche (entera, deslactosada, almendras): ");
		String tipoLeche = sc.nextLine();
		bebida.setLeche(tipoLeche);
	}

	
	public void construirSabor() {
		bebida.setSabor("Chocolate");
	}

	
	public void construirHelado() {
		bebida.setHelado(true);
	}

	
	public Bebida getBebida() {
		return bebida;
	}
}
