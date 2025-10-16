package Excepciones;

import java.util.Scanner;

public class EjercicioExcepcion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scanner =new Scanner(System.in);
		
		try {
		
		System.out.println("Dime un numero:");
		
		int numero = scanner.nextInt();
		
		System.out.println("Numero ingresado: " + numero);
		
		} catch (Exception  e) {
			
			System.out.println("Ocurrio un error: " + e);
			
		}
		
		scanner.close();

	}

}
