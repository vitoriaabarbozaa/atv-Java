package ads.coding.lista.ex10;

public class App {
	public static void main(String[] args) {
        ElevadorPredial elevador = new ElevadorPredial(0, 5);

        // tenta ultrapassar topo
        for (int i = 0; i < 7; i++) elevador.subir();

        // vai ao térreo e tenta descer abaixo do térreo
        for (int i = 0; i < 7; i++) elevador.descer();

        System.out.println("Andar final: " + elevador.getAndarAtual());
    }
}
