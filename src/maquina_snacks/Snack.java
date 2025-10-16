package maquina_snacks;

import java.io.Serializable;
import java.util.Objects;

public class Snack implements Serializable {							//El serializable es para en un futuro conectarlo a una base de datos
	
		
		private static final long serialVersionUID = 1L;
		
		private int idSnack;
		private String nombre;
		private double precio;
		private static int contadorSnack = 0;
		
		public Snack() {
			
			this.idSnack = ++Snack.contadorSnack;
			
		}
		
		public Snack(String nombre, double precio){
			
			this();									//Llama al constructor vacio (Snack de arriba)  *debe ser la primera linea*
			this.nombre = nombre;
			this.precio = precio;
			
		}

		public static int getcontadorSnack() {
			
			return contadorSnack;
		}
		
		public int getIdSnack() {
			return idSnack;
		}

		public String getNombre() {
			return nombre;
		}

		public void setNombre(String nombre) {
			this.nombre = nombre;
		}

		public double getPrecio() {
			return precio;
		}

		public void setPrecio(double precio) {
			this.precio = precio;
		}

		
		@Override
		public int hashCode() {
			return Objects.hash(idSnack, nombre, precio);
		}

		
		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			Snack other = (Snack) obj;
			return idSnack == other.idSnack && Objects.equals(nombre, other.nombre)
					&& Double.doubleToLongBits(precio) == Double.doubleToLongBits(other.precio);
		}

		@Override
		public String toString() {
			return "Snack [idSnack=" + idSnack + ", nombre=" + nombre + ", precio=" + precio + "]";
		}
		
		

}
