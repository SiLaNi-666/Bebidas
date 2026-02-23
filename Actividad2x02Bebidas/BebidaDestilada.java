package Actividad2x02Bebidas;

import java.util.Random;

public class BebidaDestilada extends BebidaAlcoholica {

	protected String nombre;
	protected double graduacion;
	
	public BebidaDestilada(String nombre, String nombre2, double graduacion) {
		super(nombre, graduacion);
		nombre = nombre2;

		Random aleatorio = new Random();
		final double MIN = 15;
		final double MAX = 45;

		this.graduacion = aleatorio.nextDouble(MAX - MIN + 1) + MIN;
	}
	
	@Override
	public double calcularPrecio() {
		double precio;
		precio = 12 + (this.graduacion / 10);

		return precio;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public double getGraduacion() {
		return graduacion;
	}

	public void setGraduacion(double graduacion) {
		this.graduacion = graduacion;
	}

	@Override
	public String toString() {
		return "BebidaDestilada [nombre=" + nombre + ", graduacion=" + graduacion + "]";
	}

}
