package EJERCICIO2;

import java.util.ArrayList;
import java.util.Iterator;

public class MainEjercicio2 {

	public static void main(String[] args) {
		
		// Creo por interfaz ya que ambos la implementan
		ArrayList<IEdificio> lista = new ArrayList<IEdificio>(5);
			
		Polideportivo p1 = new Polideportivo(1, 750);
		Polideportivo p2 = new Polideportivo(1, 2500);
		Polideportivo p3 = new Polideportivo(4, 1000);
		
		EdificioDeOficinas e1 = new EdificioDeOficinas(25, 400);
		EdificioDeOficinas e2 = new EdificioDeOficinas(40, 600);
		
		lista.add(p1);
		lista.add(p2);
		lista.add(p3);
		lista.add(e1);
		lista.add(e2);
		
		 Iterator<IEdificio> it = lista.iterator();
		   while(it.hasNext()) {
			   IEdificio obj = (IEdificio) it.next();
			   System.out.println(obj.toString());
		   }
	}

}
