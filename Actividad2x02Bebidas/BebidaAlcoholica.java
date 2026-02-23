package Actividad2x02Bebidas;

public abstract class BebidaAlcoholica extends Bebida{
	
	protected double graduacion;

	public BebidaAlcoholica(String nombre, double graduacion) {
		super(nombre);
		this.graduacion = graduacion;
	}

	public double getGraduacion() {
		return graduacion;
	}

	public void setGraduacion(double graduacion) {
		this.graduacion = graduacion;
	}
	
	@Override
	public String toString() {
		return "BebidaAlcoholica [graduacion=" + graduacion + "]";
	}
	
	
}
