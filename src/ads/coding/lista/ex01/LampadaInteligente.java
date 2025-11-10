package ads.coding.lista.ex01;

public class LampadaInteligente {
	private boolean ligada;
	private String modo;  // modo relax - modo leitura
	
	public LampadaInteligente(String modo) {
		this.modo = modo;
				this.ligada = false;
	}
	
	public void ligar() {
		ligada = true;
		System.out.println("Lampada ligada no modo:" + modo);
	}
	
	public void desligar( ) {
		ligada = false;
		System.out.println("Lampada desligada.");
	}

	public boolean isLigada() {
		return ligada;
	}
	
	public String getModo() {
		return modo;
	}
}