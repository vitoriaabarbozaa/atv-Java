package ads.coding.lista.ex08;

public class App {
	public static void main(String[] args) {
        RelogioDigital r1 = new RelogioDigital(8, 30);
        RelogioDigital r2 = new RelogioDigital(22, 45);

        // ajustes
        r1.ajustarMinuto(15); // 08:45
        r2.setHorario(23, 58);
        r2.ajustarMinuto(5);  // passa para 00:03 do dia seguinte

        System.out.println("Relógio 1: " + r1.formatHora());
        System.out.println("Relógio 2: " + r2.formatHora());
    }
}
