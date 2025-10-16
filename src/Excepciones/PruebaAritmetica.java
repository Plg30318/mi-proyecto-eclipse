package Excepciones;

public class PruebaAritmetica {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
		
		float resultado = Aritmetica.division(10, 0);
		
		System.out.println("resultado = " + resultado);
		
		} catch(Exception e) {
			
			System.out.println("Ocurrio un error: " + e);
			
		} finally {
			
			System.out.println("Se reviso la division entre 0");		//Siempre se ejecuta independientemente del try y el catch
		}

	}

}
