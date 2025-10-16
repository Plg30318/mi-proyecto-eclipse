package Repaso;

public class Persona {
	
	String nombre;
	String dni;
	int edad;
	boolean mayorEdad;
	
	public Persona(String nombre, String dni, int edad, boolean mayorEdad) {
		
		this.nombre = nombre;
		this.dni = dni;
		this.edad = edad;
		this.mayorEdad = mayorEdad;
		
	}
	
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}
	
	public boolean isMayorEdad() {
		return mayorEdad;
	}

	public void setMayorEdad(boolean mayorEdad) {
		this.mayorEdad = mayorEdad;
	}
	
	public void mayorDeEdad() {
		
		if(mayorEdad = false) {
			
			System.out.println("Es menor");
			
		} else {
			
			mayorEdad = true;
		}
	}

	public void mostrarDatos() {
		
		System.out.println("El nombre es " + nombre);
		System.out.println("La altura es " + dni);
		System.out.println("La edad es " + edad);
	}
	
	

}
