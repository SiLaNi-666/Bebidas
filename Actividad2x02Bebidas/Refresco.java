package Actividad2x02Bebidas;

import java.util.Random;

public class Refresco extends Bebida {

	protected boolean tieneGas;
	protected int cantAzucar;
	protected String nombre;
	protected int precio;

	/**
	 * 
	 * @param codigo
	 * @param nombre
	 * @param tieneGas
	 * @param cantAzucar
	 * @param nombre2
	 * @param precio
	 */
	public Refresco(String nombre, boolean tieneGas, int cantAzucar) {
		super(nombre);
		this.tieneGas = tieneGas;
		this.nombre = nombre;
		this.cantAzucar = cantAzucar;

	}

	public double calcularPrecio() {
		int precio;
		precio = 1 + (this.cantAzucar / 10);

		return precio;
	}

	public boolean isTieneGas() {
		return tieneGas;
	}

	public void setTieneGas(boolean tieneGas) {
		this.tieneGas = tieneGas;
	}

	public double getCantAzucar() {
		return cantAzucar;
	}

	public void setCantAzucar(int cantAzucar) {
		this.cantAzucar = cantAzucar;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getPrecio() {
		return precio;
	}

	public void setPrecio(int precio) {
		this.precio = precio;
	}

	@Override
	public String toString() {
		return "Refresco [tieneGas=" + tieneGas + ", cantAzucar=" + cantAzucar + ", nombre=" + nombre + ", precio="
				+ precio + "]";
	}

}
