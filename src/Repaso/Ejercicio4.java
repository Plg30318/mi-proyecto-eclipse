package Repaso;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		String nombre;
		float sueldo;
		
		List<String> nombres = new ArrayList<>();
		List<Float> sueldos = new ArrayList<>();

		
		for(int i = 1; i < 6; i++) {
			
		System.out.println("Dime el nombre completo del usuario " + i + ":");
		nombre = sc.nextLine();
		
		nombres.add(nombre);
		
		System.out.println("Ahora dime el sueldo del usuario " + i + ":");
		sueldo = sc.nextInt();
		
		sueldos.add(sueldo);
		
		sc.nextLine();
		
		}
		
		System.out.println("Lista:");
		
		for(int i = 0; i < nombres.size(); i++) {
			
			System.out.println("Nombre: " + nombres.get(i) + " --- Sueldo: " + sueldos.get(i));
		}
		
		System.out.println("---------------------------------");
		
		float maxSueldo = sueldos.get(0);
        float minSueldo = sueldos.get(0);
        
        int indiceMax = 0;
        int indiceMin = 0;

        for (int i = 1; i < sueldos.size(); i++) {
        	
            if (sueldos.get(i) > maxSueldo) {
            	
                maxSueldo = sueldos.get(i);
                indiceMax = i;
                
            }
            
            if (sueldos.get(i) < minSueldo) {
            	
                minSueldo = sueldos.get(i);
                indiceMin = i;
                
            }
        }

        System.out.println("Usuario con el sueldo más alto: " + nombres.get(indiceMax) + " --- " + maxSueldo);
        System.out.println("Usuario con el sueldo más bajo: " + nombres.get(indiceMin) + " --- " + minSueldo);
        
        System.out.println("---------------------------------");

		
		
		float suma = 0;
		
		for(int i = 0; i < sueldos.size(); i++) {
			
			suma += sueldos.get(i);
			
		}
		
		float media = suma/sueldos.size();
		
		System.out.println("Media: " + media);
			
		sc.close();

	}

}
