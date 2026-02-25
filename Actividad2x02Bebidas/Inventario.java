package Actividad2x02Bebidas;

import java.util.Arrays;

public class Inventario {

	private Bebida[] bebida;

	public Inventario(int capacidad) {
		bebida = new Bebida[capacidad]; // para crear el vector con la capacdidad dada;

	}

	// Metodo para insertar bebidas
	public boolean insertarBebida(Bebida b) {
		for (int i = 0; i < bebida.length; i++) {
			if (bebida[i] == null) { // Buscar el primer hueco libre para insetar la bebida
				bebida[i] = b; // Guarda la bebida
				return true; // Mensaje de que se pudo hacer
			}
		}
		return false; // Inventario lleno
	}

	public Bebida[] getBebida() {
		return bebida;
	}

	public void setBebida(Bebida[] bebida) {
		this.bebida = bebida;
	}

	@Override
	public String toString() {

		String listaBebidas = "";
		boolean hayBebida = false; // Para saber si hay o no bebidas en el inventario

		for (int i = 0; i < bebida.length; i++) {
			if (bebida[i] != null) { // Si no es null, es decir, si hay bebida
				listaBebidas += "(" + i + ")" + bebida[i].toString() + "\n";
				hayBebida = true; // Hay bebida
			}
		}

		// Si despues de recorrer el vector, no hay bebida, saca por pantalla que está
		// vacio
		if (!hayBebida) {
			System.out.println("El inventario está vacio");
		}
		return listaBebidas;
	}

	// Para consultar cada tipo de bebida por separado es mejor hacer un metodo por
	// cada tipo
	// Usando instanceof para verificar que esa bebida sea de esa clase
	// Similar al toString

	public String consultarRefrescos() {
		String listaRefresco = "";
		boolean hayRefresco = false;

		for (int i = 0; i < bebida.length; i++) {
			// Si el inventario SI tiene refrescos y si la bebida es de la clase Refresco
			if (bebida[i] != null && bebida[i] instanceof Refresco) {
				listaRefresco += "(" + i + ")" + bebida[i].toString() + "\n";
				hayRefresco = true;
			}
		}

		if (!hayRefresco) {
			System.out.println("No hay refrescos en el inventario");
		}
		return listaRefresco;
	}

	public String consultarFermentadas() {
		String listaFermentadas = "";
		boolean hayFermentada = false;

		for (int i = 0; i < bebida.length; i++) {
			if (bebida[i] != null && bebida[i] instanceof BebidaFermentada) {
				listaFermentadas += "(" + i + ")" + bebida[i].toString() + "\n";
				hayFermentada = true;
			}
		}

		if (!hayFermentada) {
			System.out.println("No hay bebidas fermentadas en el inventario");
		}
		return listaFermentadas;
	}

	public String consultarDestiladas() {
		String listaDestiladas = "";
		boolean hayDestiladas = false;

		for (int i = 0; i < bebida.length; i++) {
			if (bebida[i] != null && bebida[i] instanceof BebidaDestilada) {
				listaDestiladas += "(" + i + ")" + bebida[i].toString() + "\n";
				hayDestiladas = true;
			}
		}

		if (!hayDestiladas) {
			System.out.println("No hay bebidas destiladas en el inventario");
		}
		return listaDestiladas;
	}

	public int calcularGaseosos() {
		int cantGaseosos = 0;
		boolean hayGaseosos = false;
		
		for (int i = 0; i < bebida.length; i++) {
			
		}

		if (!hayGaseosos) {
			System.out.println("No hay refrescos gaseosos en el inventario");
		}
		return cantGaseosos;
	}

}
