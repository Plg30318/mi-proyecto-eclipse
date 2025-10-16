package Excepciones;

public class Ejercicio4 {

	int edad;

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad)  throws Exception {
		
		this.edad = edad;
		

		if(edad < 0 || edad > 150) {
			
			throw new Exception("Edad no valida: " + edad);
			
		
		}
	}
}
