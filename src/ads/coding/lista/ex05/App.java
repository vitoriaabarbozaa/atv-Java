package ads.coding.lista.ex05;

public class App {
	public static void main(String[] args) {
	TelevisaoSimples tv1 = new TelevisaoSimples();
	TelevisaoSimples tv2 = new TelevisaoSimples();
	
	tv1.ligar();
	tv1.mudarCanal(2);
	tv1.ajustarVolume(20);
	System.out.println("TV1 -> Canal: " + tv1.getCanal() + "| Volume: " + tv1.getVolume());
	tv1.desligar();
	
	tv2.ligar();
	tv2.mudarCanal(13);
	tv2.ajustarVolume(7);
	System.out.println("TV2 -> Canal: " + tv2.getCanal() + "| Volume: " + tv2.getVolume());
	tv2.desligar();
	}
}