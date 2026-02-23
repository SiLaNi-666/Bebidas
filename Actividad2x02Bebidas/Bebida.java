package Actividad2x02Bebidas;

public abstract class Bebida {
	
	private static int incremento; 
	
	protected int codigo;
	protected String nombre;

	public Bebida(String nombre) {
		super();
		this.codigo = incremento;
		incremento++;
		this.nombre = nombre;
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public abstract double calcularPrecio();

	@Override
	public String toString() {
		return "Bebida [codigo=" + codigo + ", nombre=" + nombre + "]";
	}

}
