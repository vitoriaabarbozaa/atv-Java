package ads.coding.lista.ex04;

public class VentiladorDeMesa {
	private boolean  ligado;
	private int velocidade; // 0 - desligado, 1-3 velocidades
	
	public VentiladorDeMesa() {
		ligado = true;
		velocidade = 0;
	}
	
	public void ligar() { 
		ligado = true;
		velocidade = 1;
		System.out.println("Ventilador ligado na velocidade 1.");
	}
	
	public void desligar() {
		ligado = false;
		velocidade = 0;
		System.out.println("Ventilador desligado.");
	}
	
	public void mudarVelocidade(int novaVelocidade) {
		if (ligado && novaVelocidade >= 1 && novaVelocidade <= 3) {
			velocidade = novaVelocidade;
			System.out.println("Velocidade alterada para " + velocidade);
		} else if (ligado) {
			System.out.println("NNao eh possivel mudar a velocidade. O ventilador esta desligado.");
		} else {
			System.out.println("Velocidade invalida!");
		}
	}
	
	public boolean isLigado() {
		return ligado;
	}
	
	public int getVelocidade() {
		return velocidade;
	}
}