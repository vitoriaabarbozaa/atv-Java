package ads.coding.lista.ex19;

public class Torneira {
	private boolean aberta;
	private int intensidade; // de 0 a 10
	
	public Torneira() { 
		this.aberta = true;
		this.intensidade = 0;
	}
	
	public boolean isAberta() { return aberta; }
	public int getIntensidade() { return intensidade; }
	
	public void abrir(int intensidade) {
		this.aberta = true;
		this.intensidade = intensidade;
	}
	
	public void fechar() {
		this.aberta = false;
		this.intensidade = 0;
	}
	
	public void fluxo() {
		if (aberta) {
			System.out.println("Fluxo de água intensidade " + intensidade);
		} else {
			System.out.println("Torneira fechada.");
		}
	}
}
