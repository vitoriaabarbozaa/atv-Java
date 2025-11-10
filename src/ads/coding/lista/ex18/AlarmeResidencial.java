package ads.coding.lista.ex18;

public class AlarmeResidencial {
	private boolean armado;
	
	public AlarmeResidencial() {
		this.armado = false;
	}
	
	public  boolean isArmado() { return armado; }
	
	public void armar() { armado = true; }
	public void desarmar() { armado = false; }
	
	public void disparar() {
		if (armado) {
			System.out.println("ALARME DISPARADO !!!");
		} else {
			System.out.println("Sistema desarmado.");
		}
	}
}
