package ads.coding.lista.ex27;

public class Termostato {

    private int temperaturaAtual;
    private int temperaturaDesejada;

    public Termostato(int tempAtual) {
        temperaturaAtual = tempAtual;
    }

    public void setTemperaturaDesejada(int tempDesejada) {
        temperaturaDesejada = tempDesejada;
        System.out.println("Temperatura desejada ajustada para " + temperaturaDesejada + "°C");
    }

    public void status() {
        if (temperaturaAtual < temperaturaDesejada) {
            System.out.println("Aquecendo... Atual: " + temperaturaAtual + "°C");
        } else if (temperaturaAtual > temperaturaDesejada) {
            System.out.println("Resfriando... Atual: " + temperaturaAtual + "°C");
        } else {
            System.out.println("Temperatura ideal atingida: " + temperaturaAtual + "°C");
        }
    }

    // Simula mudança de temperatura
    public void atualizarTemperatura(int novaTemp) {
        temperaturaAtual = novaTemp;
    }
}
