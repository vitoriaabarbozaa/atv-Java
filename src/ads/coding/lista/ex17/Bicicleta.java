package ads.coding.lista.ex17;

public class Bicicleta {
	private int marcha;
	
	public Bicicleta() {
		this.marcha = 1;
	}
	
	public int getMarcha() { return marcha;}
	
	public void aumentarMarcha() { marcha++; }
	
	public void diminuirMarcha() {
		if (marcha > 1) marcha--;
	}
	
	public void pedalar() {
		System.out.println("Pedalando na marcha " + marcha);
	}
}
