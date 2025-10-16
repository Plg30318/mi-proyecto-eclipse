package Repaso;

import java.util.Set;
import java.util.TreeSet;

public class Sets {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Set<String> conjunto = new TreeSet<>();
		conjunto.add("Carlos");
		conjunto.add("Carlos");
		conjunto.add("Pedro");
		conjunto.add("Pablo");
		
		
		System.out.println("Elementos del Set:");
		conjunto.forEach(System.out::println);
		
		//Borrar elementos del set
		
		
		System.out.println("Nuevo:");
		conjunto.remove("Pedro");
		conjunto.forEach(System.out::println);;
		
	}

}
