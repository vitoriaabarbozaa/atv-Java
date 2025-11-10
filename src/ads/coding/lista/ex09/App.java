package ads.coding.lista.ex09;

public class App {
	 public static void main(String[] args) {
	        PlayerDeMusica p1 = new PlayerDeMusica();
	        PlayerDeMusica p2 = new PlayerDeMusica();

	        p1.tocar("Faixa A");
	        p1.pausar();
	        System.out.println("Player1 -> Faixa: " + p1.getFaixaAtual() + " | Status: " + p1.getStatus());

	        p2.tocar("Faixa B");
	        System.out.println("Player2 -> Faixa: " + p2.getFaixaAtual() + " | Status: " + p2.getStatus());
	        p2.parar();
	    }
}
