package ads.coding.lista.ex03;

public class App {
	public static void main(String[] args) {
		CarroBasico carro1 = new CarroBasico();
		
		carro1.ligar();
		carro1.acelerar(30);
		System.out.println("Velocidade atual: " + carro1.getVelocidade());
		carro1.frear(10);
		carro1.desligar();
		carro1.frear(20);
		carro1.desligar();
		
		CarroBasico carro2 = new CarroBasico();
		carro2.ligar();
		carro2.acelerar(50);
		System.out.println("Velocidade carro2: " + carro2.getVelocidade());
		carro2.frear(50);
		carro2.desligar();
	}
}
