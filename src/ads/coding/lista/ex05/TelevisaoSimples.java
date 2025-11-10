package ads.coding.lista.ex05;

public class TelevisaoSimples {
	private boolean ligada;
	private int canal;
	private int volume;
	
	public TelevisaoSimples() { 
		ligada = false;
		canal = 1;
		volume = 10;
	}
	
	public void ligar() {
		ligada = true;
		System.out.println("TV ligada. Canal: " + canal + ", Volume: " + volume);
	}
	
	public void desligar() { 
		ligada = false;
		System.out.println("TV desligada.");
	}
	
	public void mudarCanal(int novoCanal) {
		if (ligada) { 
			canal = novoCanal;
			System.out.println("Canal alterado para " + canal);
		} else {
			System.out.println("TV esta desligada.");
		}
	}
	
	public void ajustarVolume(int novoVolume) {
		if (ligada) { 
			volume = novoVolume;
			System.out.println("O volume foi alterado para " + volume);
		} else {
			System.out.println("TV esta desligada.");
		}
	}
	
	public boolean isLigada() {
		return ligada;
	}
	
	public int getCanal() {
		return canal;
	}
	
	public int getVolume() {
		return volume;
	}
}
