package Repaso;

import java.util.HashMap;
import java.util.Map;

public class Mapa {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Map<String, String> persona = new HashMap<>();
		
		persona.put("nombre", "Diego");
		persona.put("apellido", "Pedro");
		persona.put("edad", "31");
		
		System.out.println("Valores del mapa:");
		persona.entrySet().forEach(System.out::println);
		
		persona.put("edad", "35");
		persona.remove("apellido");
		
		System.out.println("\nNuevos valores del mapa:");
		persona.entrySet().forEach(System.out::println);
		
		//PARA ITERAR LOS ELEMENTOS DEL MAPA POR SEPARADO
		
		System.out.println("\nValores iterados (llave, valor):");
		persona.forEach((llave, valor) -> 
			
			System.out.println("Llave: " + llave + ", Valor: " + valor)
			
		);
		
	}

}
