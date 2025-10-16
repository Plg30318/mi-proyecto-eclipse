package Repaso;

public class Bicicleta {
	
	int velocidadActual, platoActual, piñonActual;
	
	
	
	public int getVelocidadActual() {
		return velocidadActual;
	}

	public void setVelocidadActual(int velocidadActual) {
		this.velocidadActual = velocidadActual;
	}

	public int getPlatoActual() {
		return platoActual;
	}

	public void setPlatoActual(int platoActual) {
		this.platoActual = platoActual;
	}

	public int getPiñonActual() {
		return piñonActual;
	}

	public void setPiñonActual(int piñonActual) {
		this.piñonActual = piñonActual;
	}

	public void acelerar(int velocidadAcelerada) {
		
		velocidadAcelerada = velocidadActual * 2;
		
	}
	
	public void frenar(int velocidadFrenada) {
		
		velocidadFrenada = velocidadActual / 2;
		
	}
	
	public void cambiarPlato(int plato) {
		
		this.platoActual = plato;
		
		
	}
	
	public void cambiarPiñon(int piñon) {
		
		this.piñonActual = piñon;
		
	}
	

}
