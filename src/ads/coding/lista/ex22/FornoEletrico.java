package ads.coding.lista.ex22;

public class FornoEletrico {

    private boolean ligado = false;
    private int temperatura = 0;

    public void ligar() {
        ligado = true;
        System.out.println("Forno ligado.");
    }

    public void desligar() {
        ligado = false;
        System.out.println("Forno desligado.");
    }

    public void setTemperatura(int temp) {
        temperatura = temp;
        System.out.println("Temperatura ajustada para " + temperatura + "°C");
    }

    public void exibirStatus() {
        System.out.println("Forno " + (ligado ? "ligado" : "desligado") + ", Temperatura: " + temperatura + "°C");
    }
}
