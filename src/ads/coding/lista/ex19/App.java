package ads.coding.lista.ex19;

public class App {
	public static void main(String[] args) {
		Torneira t1 = new Torneira();
		Torneira t2 = new Torneira();
		
		t1.abrir(3);
		t2.abrir(8);
		
		t1.fluxo();
		t2.fluxo();
	}
}
