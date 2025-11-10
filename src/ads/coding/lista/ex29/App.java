package ads.coding.lista.ex29;

public class App {

    public static void main(String[] args) {
        TanqueDeAgua tanque = new TanqueDeAgua(100);

        tanque.encher(50);
        tanque.esvaziar(60); // tenta esvaziar além do mínimo
        tanque.encher(120);  // tenta encher além do máximo
    }

}
