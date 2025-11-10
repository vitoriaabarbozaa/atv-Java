package ads.coding.lista.ex01;

public class App {
	public static void main(String[] args) {
		LampadaInteligente lamp1 = new LampadaInteligente("Leitura");
		LampadaInteligente lamp2 = new LampadaInteligente("Relax");
		
		lamp1.ligar();
		System.out.println("Estado da lamp1: " + (lamp1.isLigada() ? "Ligada" : "Desligada"));
		lamp1.desligar();
		
		lamp2.ligar();
		System.out.println("Estado da lamp2: " + (lamp2.isLigada() ? "Ligada" : "Desligada"));
		lamp2.desligar();
		
	}
}
