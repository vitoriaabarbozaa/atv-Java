package ads.coding.lista.ex11;

public class App {
	 public static void main(String[] args) {
	        ControleDeVolume ctrl = new ControleDeVolume(0, 100, 10);

	        ctrl.aumentar();
	        ctrl.aumentar();
	        ctrl.setMudo(true);
	        ctrl.aumentar(); // não muda enquanto mudo
	        ctrl.setMudo(false);
	        ctrl.diminuir();
	        System.out.println("Volume final: " + ctrl.getVolume() + " | Mudo: " + ctrl.isMudo());
	    }
}
