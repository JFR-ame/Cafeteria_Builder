package main;

import builder.*;
import director.Director;
import model.Bebida;
import java.util.Scanner;

/**
 * Clase principal del programa. Permite al usuario elegir una bebida del menú,
 * construirla paso a paso y mostrar el resultado.
 */
public class Main {
	public static void main(String[] args) {
		Director director = new Director();
		Scanner sc = new Scanner(System.in);

		// Menú principal
		System.out.println("Seleccione una bebida:");
		System.out.println("1. ChocoTin");
		System.out.println("2. Frezzberry");
		System.out.println("3. Bananini");
		System.out.print("Opción: ");
		int opcion = sc.nextInt();
		sc.nextLine(); // limpiar buffer

		Bebida bebida = null;

		// Asignar builder según la opción elegida
		switch (opcion) {
		case 1:
			director.setBuilder(new ChocoTinBuilder());
			bebida = director.construirBebida();
			break;
		case 2:
			director.setBuilder(new FrezzberryBuilder());
			bebida = director.construirBebida();
			break;
		case 3:
			director.setBuilder(new BananiniBuilder());
			bebida = director.construirBebida();
			break;
		default:
			System.out.println("Opción no válida");
			break;
		}

		// Mostrar la bebida final
		if (bebida != null) {
			System.out.println("\n✅ Bebida preparada:");
			System.out.println(bebida);
		}
	}
}
