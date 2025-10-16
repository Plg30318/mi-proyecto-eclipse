package Excepciones;

import java.util.Scanner;

public class EjercicioPizarra {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scanner = new Scanner(System.in);
		
		try {
		System.out.println("Dime un divisor de 100:");
		int numero = Integer.parseInt(scanner.nextLine());
		
		int numeroDividido = 100 / numero;
		
		System.out.println("Dime otro numero:");
		int otro = Integer.parseInt(scanner.nextLine());
		
		System.out.println("Suma: " + (numeroDividido + otro));
		
		} catch(NumberFormatException e) {
			
			System.out.println("Ocurrio un error: " + e);
			
		} catch(ArithmeticException e) {
			
			System.out.println("Ocurrio un error, No se puede dividir por 0: " + e);
			
		} finally {
			
			System.out.println("Adios");
			
		}
		
		scanner.close();

	}

}
