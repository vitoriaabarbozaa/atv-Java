package ads.coding.lista.ex30;

public class App {

    public static void main(String[] args) {
        Computador pc = new Computador();

        pc.ligar();
        pc.abrirApp("Navegador");
        pc.abrirApp("Editor de Texto");
        pc.status();
        pc.reiniciar();
        pc.status();
        pc.desligar();
        pc.status();
    }
}
