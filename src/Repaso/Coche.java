package Repaso;

public class Coche {
	
	private String marca;
	private String modelo;
	private int año;
	
	
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public String getModelo() {
		return modelo;
	}
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public int getAño() {
		return año;
	}
	public void setAño(int año) {
		this.año = año;
	}
	
	public void mostrarInformacion() {
		
		System.out.println("La marca del coche es " + marca + "\n El modelo del coche es " + modelo+ "\n El año del coche es " + año);
		
	}

}
