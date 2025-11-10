package ads.coding.lista.ex14;

public class App {
	public static void main(String[] args) {
        BateriaDeCelular bateria = new BateriaDeCelular(50);

        bateria.consumir(30);
        bateria.consumir(30); // quase esgota
        System.out.println("Nível atual: " + bateria.getNivel() + "% | Vazia? " + bateria.estaVazia());

        bateria.carregar(60);
        System.out.println("Nível após carga: " + bateria.getNivel() + "%");
    }
}
