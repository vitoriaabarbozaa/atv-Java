package ads.coding.lista.ex03;

public class CarroBasico {
	private boolean ligado;
	private int velocidade;
	
	public CarroBasico() {
		ligado = false;
		velocidade = 0;
	
	}
	
	public void ligar() {
		ligado = true;
		System.out.println("Carro ligado.");
	}
	
	public void desligar() {
		if (velocidade == 0) {
			ligado = false;
			System.out.println("Carro desligado");
		} else {
			System.out.println("Nao pode desligar o carro em movimento!");
		}
	}
	
	public void acelerar(int valor) {
		if (ligado) {
			velocidade += valor;
			System.out.println("Acelerando: velocidade = " + velocidade + " km/h");
		} else {
			System.out.println("Carro esta desligado!");
		}
	}
	
	public void frear(int valor) {
		if (velocidade > 0) {
			velocidade -= valor;
			if (velocidade < 0) velocidade = 0;
			System.out.println("Freand: velocidade = " + velocidade + " km/h");
		}
	}
	
	public boolean isLigado() {
		return ligado;
	}
	
	public int getVelocidade() {
		return velocidade;
	}
}
