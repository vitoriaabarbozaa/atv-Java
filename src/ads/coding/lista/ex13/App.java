package ads.coding.lista.ex13;

public class App {
	  public static void main(String[] args) {
	        MaquinaDeCafe maq = new MaquinaDeCafe(50, 10, 50);

	        // preparo válido
	        maq.preparar(MaquinaDeCafe.Bebida.EXPRESSO);

	        // tenta preparar novamente sem recursos suficientes
	        maq.preparar(MaquinaDeCafe.Bebida.CAPPUCCINO);

	        // reabastece e prepara
	        maq.reabastecer(100, 20, 100);
	        maq.preparar(MaquinaDeCafe.Bebida.CAPPUCCINO);

	        System.out.println("Recursos finais — Água: " + maq.getAguaMl() + "ml, Café: " + maq.getCafeGramas() + "g, Leite: " + maq.getLeiteMl() + "ml");
	    }
}
