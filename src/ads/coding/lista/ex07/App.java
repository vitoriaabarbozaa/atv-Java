package ads.coding.lista.ex07;

public class App {
	public static void main(String[] args) {
        TermometroAmbiente sala = new TermometroAmbiente("Sala", 25.0);
        TermometroAmbiente cozinha = new TermometroAmbiente("Cozinha", 28.5);

        // atualizações de leitura
        sala.atualizarLeitura(24.2);
        cozinha.atualizarLeitura(29.0);

        System.out.println(sala.getLocal() + " -> " + sala.getTemperaturaCelsius() + " °C");
        System.out.println(cozinha.getLocal() + " -> " + cozinha.getTemperaturaCelsius() + " °C");
    }
}
