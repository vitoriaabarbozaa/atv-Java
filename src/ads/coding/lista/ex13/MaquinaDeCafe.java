package ads.coding.lista.ex13;

public class MaquinaDeCafe {
	 public enum Bebida { EXPRESSO, CAFE_COM_LEITE, CAPPUCCINO }

	    private int aguaMl;
	    private int cafeGramas;
	    private int leiteMl;

	    public MaquinaDeCafe(int aguaMl, int cafeGramas, int leiteMl) {
	        this.aguaMl = aguaMl;
	        this.cafeGramas = cafeGramas;
	        this.leiteMl = leiteMl;
	    }

	    public boolean preparar(Bebida bebida) {
	        int aguaNec = 0, cafeNec = 0, leiteNec = 0;
	        switch (bebida) {
	            case EXPRESSO: aguaNec = 30; cafeNec = 8; break;
	            case CAFE_COM_LEITE: aguaNec = 30; cafeNec = 6; leiteNec = 60; break;
	            case CAPPUCCINO: aguaNec = 40; cafeNec = 7; leiteNec = 80; break;
	        }

	        if (aguaMl < aguaNec || cafeGramas < cafeNec || leiteMl < leiteNec) {
	            System.out.println("Recursos insuficientes para " + bebida);
	            return false;
	        }

	        aguaMl -= aguaNec;
	        cafeGramas -= cafeNec;
	        leiteMl -= leiteNec;
	        System.out.println("Preparando " + bebida + " — pronto!");
	        return true;
	    }

	    public void reabastecer(int agua, int cafe, int leite) {
	        this.aguaMl += agua;
	        this.cafeGramas += cafe;
	        this.leiteMl += leite;
	        System.out.println("Reabastecido: +" + agua + "ml água, +" + cafe + "g café, +" + leite + "ml leite");
	    }

	    public int getAguaMl() { return aguaMl; }
	    public int getCafeGramas() { return cafeGramas; }
	    public int getLeiteMl() { return leiteMl; }
}
