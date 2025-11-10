package ads.coding.lista.ex20;

public class App {
	
    public static void main(String[] args) {
        Liquidificador l = new Liquidificador();
        l.bater(); // tentativa desligado
        l.ligar();
        l.setVelocidade(3);
        l.bater(); // agora funciona
    }
}
