package Excepciones;

import java.util.ArrayList;
import java.util.List;

public class lamda {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List <String> miLista = new ArrayList<String>();
		
		miLista.add("Hola");
		miLista.add("Adios");
		
		miLista.forEach( elemento -> {
			System.out.println("Elemento: " + elemento);
		} );
		
	}

}
