package ads.coding.lista.ex23;

public class App {

    public static void main(String[] args) {
        Geladeira g = new Geladeira();
        g.abrirPorta();
        g.status();
        g.fecharPorta();
        g.ajustarTemperatura(3);
        g.status();
    }
}
