package ads.coding.lista.ex23;

public class Geladeira {

    private int temperatura = 5;
    private boolean portaAberta = false;

    public void abrirPorta() {
        portaAberta = true;
        System.out.println("Porta aberta!");
    }

    public void fecharPorta() {
        portaAberta = false;
        System.out.println("Porta fechada!");
    }

    public void ajustarTemperatura(int temp) {
        temperatura = temp;
        System.out.println("Temperatura ajustada para " + temperatura + "°C");
    }

    public void status() {
        System.out.println("Geladeira: " + (portaAberta ? "Porta aberta" : "Porta fechada") + ", Temperatura interna: " + temperatura + "°C");
    }
}
