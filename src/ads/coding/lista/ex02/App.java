package ads.coding.lista.ex02;

public class App {
	public static void main(String[] args) {
		PortaComTranca porta = new PortaComTranca();
		
		porta.abrir(); // tenta abrir a porta trancada
		porta.destrancar();
		porta.abrir(); // agora ela abre
		System.out.println("Estado da porta -> Aberta: " + porta.isAberta() + ", Trancada: " + porta.isTrancada());
		porta.fechar();
		porta.trancar();
	}
}
