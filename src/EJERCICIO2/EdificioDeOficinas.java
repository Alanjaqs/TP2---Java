package EJERCICIO2;

public class EdificioDeOficinas implements IEdificio{

	// Atributos
	private int numeroOficinas;
	private double superficie;
	
	// Constructor
	public EdificioDeOficinas(int nroOfi, double superficie) {
		this.numeroOficinas = nroOfi;
		this.superficie = superficie;
	}
	
	public int getNumeroOficinas() {
		return numeroOficinas;
	}
	
	@Override
	public double getSuperficieEdificio() {
		return superficie;
	}

	@Override
	public String toString() {
		return "EdificioDeOficinas [numeroOficinas=" + numeroOficinas + ", superficie=" + superficie + "]";
	}
	
	
}
