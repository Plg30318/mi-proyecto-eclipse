package Excepciones;

import java.util.Scanner;

public class Ejercicio4Main {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		Scanner scanner = new Scanner(System.in);
		
		Ejercicio4 edad = new Ejercicio4();
		
		System.out.println("Dime tu edad:");
		
		edad.setEdad(scanner.nextInt());
		
		scanner.close();

	}

}
