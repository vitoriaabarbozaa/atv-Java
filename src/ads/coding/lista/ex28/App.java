package ads.coding.lista.ex28;

public class App {

    public static void main(String[] args) {
        SensorDePresenca sensor = new SensorDePresenca();

        sensor.detectarPresenca(); // sensor inativo
        sensor.ativar();
        sensor.detectarPresenca(); // sensor ativo
    }
}
