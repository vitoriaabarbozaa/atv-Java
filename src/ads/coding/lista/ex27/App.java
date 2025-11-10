package ads.coding.lista.ex27;

public class App {

    public static void main(String[] args) {
        Termostato t1 = new Termostato(18);
        Termostato t2 = new Termostato(28);

        t1.setTemperaturaDesejada(22);
        t2.setTemperaturaDesejada(25);

        t1.status();
        t2.status();

        // Simulando alteração de temperatura
        t1.atualizarTemperatura(22);
        t1.status();
    }
}
