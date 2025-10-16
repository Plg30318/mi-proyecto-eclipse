package Repaso;

public class MainAnimal {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Animal perro = new Animal();
		
		perro.setNombre("Tony");
		perro.setEdad(2);
		perro.setRaza("Pitbull");
		
		System.out.println("El nombre del perro es " + perro.getNombre() + "\n La edad es " + perro.getEdad() + "\n La raza es " + perro.getRaza());
		
	}
}
