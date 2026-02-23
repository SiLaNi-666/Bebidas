package Actividad2x02Bebidas;

import java.util.Arrays;

public class Inventario {

	private Bebida[] bebida;

	public Inventario(int capacidad) {
		bebida = new Bebida[capacidad]; //para crear el vector con la capacdidad dada;

	}
	
	//Metodo para insertar bebidas
	public boolean insertarBebida(Bebida b) {
		for(int i = 0; i < bebida.length; i++) {
			if(bebida[i] == null) { //Buscar el primer hueco libre para insetar la bebida
				bebida[i] = b;		//Guarda la bebida
				return true;		//Mensaje de que se pudo hacer
			}
		}
		return false; //Inventario lleno
	}
	

	public Bebida[] getBebida() {
		return bebida;
	}

	public void setBebida(Bebida[] bebida) {
		this.bebida = bebida;
	}

	@Override
	public String toString() {
		return "Inventario [bebida=" + Arrays.toString(bebida) + "]";
	}
}
