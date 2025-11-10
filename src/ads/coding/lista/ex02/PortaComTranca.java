package ads.coding.lista.ex02;

public class PortaComTranca {
	private boolean aberta;
	private boolean trancada;
	
	public PortaComTranca() {
		aberta = false;
		trancada = true;
	}
	
	public void destrancar() {
		trancada = false;
		System.out.println("Porta destrancada.");
	}
	
	public void trancar() {
		if (!trancada) {
			System.out.println("Porta aberta.");
		} else {
			System.out.println("Nao eh possivel abrir: porta esta trancada!");
		}
	}
	
	public void fechar() {
		aberta = false;
		System.out.println("Porta fechada.");
	}
	
	public void abrir() {
		if (!trancada) {
	    aberta = true;
	    System.out.println("Porta aberta.");
		} else {
	    System.out.println("Não é possível abrir: porta está trancada!");
	    
		}
	}
	
	public boolean isAberta() {
		return aberta;
	}
	
	public boolean isTrancada() {
		return trancada;
	}
}
