package Actividad2x02Bebidas;

import java.util.Random;
import java.util.Scanner;

public class Principal {

	public static int escribirMenuOpciones() {
		Scanner teclado = new Scanner(System.in);
		int opcion;

		System.out.println("0) Salir del programa");
		System.out.println("1) Rellenar el inventario con bebidas generadas de forma aleatoria");
		System.out.println("2) Consultar todas las bebidas del inventario");
		System.out.println("3) Consultar los refrescos del inventario");
		System.out.println("4) Consultar las bebidas fermentadas del inventario");
		System.out.println("5) Consultar las bebidas destiladas del inventario");
		System.out.println("6) Consultar las bebidas con precio comprendido entre dos limites");
		System.out.println("7) Consultar el numero de refrescos gaseosos del inventario");
		opcion = teclado.nextInt();

		return opcion;
	}

	private static String generarNombreRefresco() {
		final String[] NOMBRES = { "Limonada", "cola", "gaseosa", "te helado", "granizado", "ponche" };

		Random aleatorio = new Random();
		int i = aleatorio.nextInt(NOMBRES.length);

		String nombreRandom = NOMBRES[i];

		return nombreRandom;
	}

	private static String generarNombreDestilada() {
		final String[] NOMBRES = { "Anis", "Pacharan", "Ginebra", "Cognac", "Ron", "Vodka", "Whisky", "Tequila" };

		Random aleatorio = new Random();
		int i = aleatorio.nextInt(NOMBRES.length);

		String nombreRandom = NOMBRES[i];

		return nombreRandom;
	}

	private static String generarNombreFermentada() {
		final String[] NOMBRES = { "Sidra", "Cerveza", "Vino", "Sake", "Hidromiel" };

		Random aleatorio = new Random();
		int i = aleatorio.nextInt(NOMBRES.length);

		String nombreRandom = NOMBRES[i];

		return nombreRandom;
	}

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		int opcion;
		Inventario inventario = new Inventario(20);

		do {

			opcion = escribirMenuOpciones();

			switch (opcion) {
			case 1:
				Random aleatorio = new Random();
				int cantBebidas;
				System.out.println("¿Numero de bebidas?");
				cantBebidas = teclado.nextInt();

				int cantRefrescos = 0;
				int cantFermentadas = 0;
				int cantDestiladas = 0;

				for (int i = 0; i < cantBebidas; i++) {

					int tipoBebida = aleatorio.nextInt(3);

					if (tipoBebida == 0) {
						// Generar datos en refresco
						String nombre = generarNombreRefresco();
						final int MIN = 4;
						final int MAX = 35;
						int azucar = aleatorio.nextInt(MAX - MIN + 1) + MIN;
						boolean gas = aleatorio.nextBoolean();

						// Crear el objeo e intentar agregar
						if (inventario.insertarBebida(new Refresco(nombre, gas, azucar))) {
							cantRefrescos++;
						}

					} else if (tipoBebida == 1) {
						// Generar datos en refresco
						String nombre = generarNombreFermentada();
						final double MIN = 3.5;
						final double MAX = 15;

						double graduacion = aleatorio.nextDouble(MAX - MIN + 1) + MIN;
						boolean gas = aleatorio.nextBoolean();

						// Crear el objeo e intentar agregar
						if (inventario.insertarBebida(new BebidaFermentada(nombre, graduacion))) {
							cantFermentadas++;
						}

					} else {
						// Generar datos en refresco
						String nombre = generarNombreDestilada();
						final double MIN = 15;
						final double MAX = 45;

						double graduacion = aleatorio.nextDouble(MAX - MIN + 1) + MIN;
						boolean gas = aleatorio.nextBoolean();

						// Crear el objeo e intentar agregar
						if (inventario.insertarBebida(new BebidaFermentada(nombre, graduacion))) {
							cantDestiladas++;
						}
					}
				}

				System.out.println("Se han insertado " + cantRefrescos + " refrescos en el inventario");
				System.out.println("Se han insertado " + cantFermentadas + " bebidas fermentadas en el inventario");
				System.out.println("Se han insertado " + cantDestiladas + " bebidas destiladas en el inventario");
				
				break;
			case 2:

				String contenidoInventario = inventario.toString();

				// 1.Consultar el contenido del inventario (haya o no haya bebidas)
				System.out.println(contenidoInventario);

				// Ahora si hay bebidas, (si NO está vacio), contador para contar
				// cuantas bebidas hay en el inventario
				if (!contenidoInventario.equals("El inventario está vacio")) {
					int contador = 0;

					for (Bebida b : inventario.getBebida()) {
						if (b != null) {
							contador++;
						}
					}

					// El for de arriba es lo mismo que si se hace lo siguiente:
					/*
					 * Bebida[] lista = miInventario.getBebida(); 
					 * for (int i = 0; i < lista.length; i++) { 
					   		Bebida b = lista[i]; // Tienes que sacar tú el objeto del array manualmente 
					   		if (b != null) { 
					   		System.out.println(b); 
					   		} 
					   	}
					 */

					System.out.println("Se han consultado " + contador + " bebidas del inventario");
				}
				
				break;
			case 3:
				// IMPORTANTE QUE SEA .consultarRefrescos
				String refrescosInventario = inventario.consultarRefrescos();

				// 1. Consultar los refrescos del inventario
				System.out.println(refrescosInventario);

				// Comprobar que no esté vacío y si no lo está, contar cuantas hay
				if (!refrescosInventario.equals("No hay refrescos en el inventario")) {
					int contador = 0;
					for (Bebida b : inventario.getBebida()) {
						if (b != null && b instanceof Refresco) {
							contador++;
						}
					}
					System.out.println("Se han consultado " + contador + " refrescos del inventario");
				}
				
				break;
			case 4:

				String fermentadasInventario = inventario.consultarFermentadas();

				System.out.println(fermentadasInventario);

				if (!fermentadasInventario.equals("No hay bebidas fermentadas en el inventario")) {
					int contador = 0;
					for (Bebida b : inventario.getBebida()) {
						if (b != null && b instanceof BebidaFermentada) {
							contador++;
						}
					}
					System.out.println("Se han consultado " + contador + " bebidas fermentadas del inventario");
				}
				
				break;
			case 5:

				String destiladasInventario = inventario.consultarDestiladas();

				System.out.println(destiladasInventario);

				if (!destiladasInventario.equals("No hay bebidas destiladas en el inventario")) {
					int contador = 0;
					for (Bebida b : inventario.getBebida()) {
						if (b != null && b instanceof BebidaDestilada) {
							contador++;
						}
					}
					System.out.println("Se han consultado " + contador + " bebidas destiladas del inventario");
				}
				
				break;
			case 6:

			case 7:

			}

		} while (opcion != 0);

	}

}
