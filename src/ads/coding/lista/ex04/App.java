package ads.coding.lista.ex04;

public class App {
	public static void maind (String[] args) {
		VentiladorDeMesa vent = new VentiladorDeMesa();
		
		vent.mudarVelocidade(2);  // nao vai funcionar ja que o ventilador ta desligado
		vent.ligar();
		vent.mudarVelocidade(3);
		System.out.println("Ventilador ligado? " + vent.isLigado() + "| Velocidade: " + vent.getVelocidade());
		vent.desligar();
	}
}