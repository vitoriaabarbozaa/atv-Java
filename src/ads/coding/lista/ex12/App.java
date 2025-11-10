package ads.coding.lista.ex12;

public class App {
	 public static void main(String[] args) throws InterruptedException {
	        Cronometro c1 = new Cronometro();
	        Cronometro c2 = new Cronometro();

	        c1.iniciar();
	        Thread.sleep(300); // simula tempo decorrido
	        c1.parar();

	        c2.iniciar();
	        Thread.sleep(500);
	        c2.parar();

	        System.out.println("Cronômetro 1: " + c1.getTempoDecorridoSegundos() + " s");
	        System.out.println("Cronômetro 2: " + c2.getTempoDecorridoSegundos() + " s");
	    }
}
