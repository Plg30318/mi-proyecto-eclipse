package Repaso;

import java.util.Scanner;

public class SistemaAdministracionCuentas {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scanner= new Scanner(System.in);
		
		int i;
		
		do {
			
		System.out.println("----------MENU----------");
		System.out.println("1. Crear cuenta");
		System.out.println("2. Eliminar cuenta");
		System.out.println("3. Salir");
		System.out.println("Elige una opcion:");
		
		i = scanner.nextInt();
		
		if(i == 1) {
			
			System.out.println("Cuenta creada.");
			
		} else if(i == 2) {
			
			System.out.println("Cuenta eliminada.");
			
		} else if (i == 3) {
			
			System.out.println("Saliendo del sistema. Hasta pronto!");
			
		} else {
			
			System.out.println("Numero no valido.");
		}
		
		
		} while(!(i == 3));
		
		scanner.close();

	}

}
