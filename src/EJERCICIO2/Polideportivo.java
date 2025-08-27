package EJERCICIO2;

public class Polideportivo implements IEdificio, IInstalacionDeportiva{

	// Atributos
	private int tipoDeinstalacion;
	private double superficie;
	
	// Constructor
	public Polideportivo(int tipo, double superficie) {
		this.tipoDeinstalacion = tipo;
		this.superficie = superficie;
	}
	
	@Override
	public int getTipoDeInstalacion() {
		return tipoDeinstalacion;
	}

	@Override
	public double getSuperficieEdificio() {
		return superficie;
	}

	@Override
	public String toString() {
		return "Polideportivo [tipoDeinstalacion=" + tipoDeinstalacion + ", superficie=" + superficie + "]";
	}
	
	

}
