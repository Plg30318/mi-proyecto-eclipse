package Excepciones;

public class Excepciones {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int valor1 = 10, valor2 = 0;
		try {
			
			float resultado = valor1 / valor2;
			System.out.println("resultado = " + resultado);
		
		} catch(Exception e) {
			
			System.out.println("Ocurrio un error: " + e);
			
		}

	}

}
