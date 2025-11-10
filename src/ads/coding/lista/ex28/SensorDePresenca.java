package ads.coding.lista.ex28;

public class SensorDePresenca {

    private boolean ativo = false;

    public void ativar() {
        ativo = true;
        System.out.println("Sensor ativado.");
    }

    public void desativar() {
        ativo = false;
        System.out.println("Sensor desativado.");
    }

    public void detectarPresenca() {
        if (ativo) {
            System.out.println("Presença detectada! Acionando sistema...");
        } else {
            System.out.println("Sensor inativo. Nada detectado.");
        }
    }
}
