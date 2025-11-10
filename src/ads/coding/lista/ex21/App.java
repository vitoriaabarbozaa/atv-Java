package ads.coding.lista.ex21;

public class App {

    public static void main(String[] args) {
        PedidoDeLanche p1 = new PedidoDeLanche("Pequeno", false, true);
        PedidoDeLanche p2 = new PedidoDeLanche("Grande", true, true);
        p1.mostrarPedido();
        p2.mostrarPedido();
    }

}
