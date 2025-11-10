package ads.coding.lista.ex07;

public class TermometroAmbiente {
	private String local;
    private double temperaturaCelsius;

    public TermometroAmbiente(String local, double temperaturaInicial) {
        this.local = local;
        this.temperaturaCelsius = temperaturaInicial;
    }

    public void atualizarLeitura(double novaTemperatura) {
        this.temperaturaCelsius = novaTemperatura;
        System.out.println("[" + local + "] leitura atualizada: " + temperaturaCelsius + " °C");
    }

    public String getLocal() {
        return local;
    }

    public double getTemperaturaCelsius() {
        return temperaturaCelsius;
    }
}
