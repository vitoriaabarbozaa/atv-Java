package ads.coding.lista.ex15;

public class App {
	public static void main(String[] args) {
        Semaforo s1 = new Semaforo();
        Semaforo s2 = new Semaforo();

        // ciclos independentes
        s1.avancar(); // VERMELHO -> VERDE
        s1.avancar(); // VERDE -> AMARELO

        s2.avancar(); // VERMELHO -> VERDE

        System.out.println("S1: " + s1.getCorAtual());
        System.out.println("S2: " + s2.getCorAtual());
    }
}
