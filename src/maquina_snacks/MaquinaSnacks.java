package maquina_snacks;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MaquinaSnacks {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		maquinaSnacks();

	}
	
	public static void maquinaSnacks() {
		
		boolean salir= false;
		Scanner consola = new Scanner(System.in);
		
		List<Snack> productos = new ArrayList<>();
		System.out.println("*** Maquina de Snacks ***");
		Snacks.mostrarSnack();
		while(!salir) {
			
			try {
				
				int opcion = mostrarMenu(consola);
				salir = ejecutarOpciones(opcion, consola, productos);
				
			}catch(Exception e) {
				
				System.out.println("Ocurrio un error: " + e.getMessage());
				
			}
			
			finally {
				
				System.out.println();
				
			}
		}
		
		
	}
	
	private static int mostrarMenu(Scanner consola) {
		
		System.out.println("""
				Menu:
				1. Comprar snack
				2. Mostrar ticket
				3. Agregar Nuevo Snack
				4. Salir
				Elige una opcion:\s""");
		//Leemos y retonamos la opcion seleccionada
		
		return Integer.parseInt(consola.nextLine());

		
	}
	
	private static boolean ejecutarOpciones(int opcion, Scanner consola, List<Snack> productos) {
		
		boolean salir = false;
		switch(opcion) {
		
		case 1 -> comprarSnack(consola, productos);
		case 2 -> mostrarTicket(productos);
		case 3 -> agregarSnack(consola);
		case 4 -> {
			
			System.out.println("Regresa pronto!");
			salir = true;
		}
		
		default -> System.out.println("Numero no valido");
		
		}
		
		return salir;
	}
	
	private static void comprarSnack(Scanner consola, List<Snack> productos) {
		
		System.out.println("Que snack quiere comprar (id)? ");
		
		int idSnack = Integer.parseInt(consola.nextLine());
		
		boolean snackEncontrado = false;
		for(Snack snack: Snacks.getSnacks()) {
			
			if(idSnack == snack.getIdSnack()) {
				
				productos.add(snack);
				System.out.println("Ok, Snack agregado: " + snack);
				
				snackEncontrado = true;
				break;
			}
			
		}
		
		if(!snackEncontrado) {
			
			System.out.println("Id de snack no encontrad: " + idSnack);
		}
		
		
	}
	
	private static void mostrarTicket(List<Snack> productos) {
		
		String ticket = "*** Ticket de Venta ***";
		double total = 0.0;
		
		for(Snack producto: productos) {
			
			ticket += "n\t-" + producto.getNombre() + " - $" + producto.getPrecio();
			total += producto.getPrecio();
		}
		
		ticket += "n\tTotal -> $" + total;
		System.out.println(ticket);
		
	}
	
	private static void agregarSnack(Scanner consola) {
		
		System.out.println("Nombre del snack: ");
		
		String nombre = consola.nextLine();
		
		System.out.println("Precio del sanck: ");
		
		double precio = Double.parseDouble(consola.nextLine());
		
		Snacks.agregarSnack(new Snack(nombre, precio));
		System.out.println("Tu snck se ha guardado correctamente");
		
		Snacks.mostrarSnack();
		
		
		
	}

}
