package ads.coding.lista.ex22;

public class App {

    public static void main(String[] args) {
        FornoEletrico f1 = new FornoEletrico();
        FornoEletrico f2 = new FornoEletrico();

        f1.ligar();
        f1.setTemperatura(180);
        f1.exibirStatus();

        f2.ligar();
        f2.setTemperatura(220);
        f2.exibirStatus();
    }
}
