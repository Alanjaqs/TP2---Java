package EJERCICIO1;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Iterator;

public class MainEjercicio1_d {

	public static void main(String[] args) {
		
		// Crear empleados
		 Persona p1 = new Persona(
		            "20123456", "Juan", "Pérez",
		            LocalDate.of(1990, 3, 14), "Masculino",
		            "Av. Siempre Viva 742, CABA", "11-5555-1234",
		            "juan.perez@empresa.com"
		  );
	
		 Persona p2 = new Persona(
		            "23876543", "María", "Gómez",
		            LocalDate.of(1993, 6, 21), "Femenino",
		            "Calle Mitre 123, Lanús", "11-4444-9876",
		            "maria.gomez@empresa.com"
		  );
	
		  Persona p3 = new Persona(
		            "25678901", "Lucas", "Fernández",
		            LocalDate.of(1988, 11, 5), "Masculino",
		            "San Martín 890, Quilmes", "11-4777-2233",
		            "lucas.fernandez@empresa.com"
		  );
	
		  Persona p4 = new Persona(
		            "27901234", "Carla", "López",
		            LocalDate.of(1999, 1, 28), "Femenino",
		            "Belgrano 450, Morón", "11-4666-8899",
		            "carla.lopez@empresa.com"
		   );
	
		   Persona p5 = new Persona(
		            "21456789", "Sofía", "Rojas",
		            LocalDate.of(1986, 12, 3), "Femenino",
		            "Rivadavia 2100, CABA", "11-4333-1122",
		            "sofia.rojas@empresa.com"
		   );
		   
		   // Guardar personas en HashSet
		   HashSet<Persona> listaPersonas = new HashSet<Persona>();
		   
		   listaPersonas.add(p1);
		   listaPersonas.add(p2);
		   listaPersonas.add(p3);
		   listaPersonas.add(p4);
		   listaPersonas.add(p5);
		   
		// Mostrar info con Iterator
		   Iterator<Persona> it = listaPersonas.iterator();
		   while(it.hasNext()) {
			   Persona p = (Persona) it.next();
			   System.out.println(p.toString());
		   }

	}

}
