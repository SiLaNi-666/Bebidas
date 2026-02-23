package Actividad2x02Bebidas;

import java.util.Random;

public class BebidaFermentada extends BebidaAlcoholica {

	protected double graduacion;
	protected String nombre;

	public BebidaFermentada( String nombre, double graduacion) {
		super(nombre, graduacion);
		this.graduacion = graduacion;
		this.nombre = nombre;
	}
	
	@Override
	public double calcularPrecio() {
		double precio;
		precio = 5 + (this.graduacion / 10);

		return precio;
	}

	public double getGraduacion() {
		return graduacion;
	}

	public void setGraduacion(double graduacion) {
		this.graduacion = graduacion;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	@Override
	public String toString() {
		return "BebidaFermentada [graduacion=" + graduacion + ", nombre=" + nombre + "]";
	}
}
