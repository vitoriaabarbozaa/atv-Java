package ads.coding.lista.ex30;

public class Computador {

    private boolean ligado = false;
    private String appAtivo = "";

    public void ligar() {
        ligado = true;
        System.out.println("Computador ligado.");
    }

    public void desligar() {
        ligado = false;
        appAtivo = "";
        System.out.println("Computador desligado.");
    }

    public void reiniciar() {
        if(ligado) {
            appAtivo = "";
            System.out.println("Computador reiniciado.");
        } else {
            System.out.println("Não é possível reiniciar. Computador desligado.");
        }
    }

    public void abrirApp(String app) {
        if(ligado) {
            appAtivo = app;
            System.out.println("Abrindo aplicativo: " + appAtivo);
        } else {
            System.out.println("Computador desligado. Não é possível abrir aplicativo.");
        }
    }

    public void status() {
        System.out.println("Computador " + (ligado ? "ligado" : "desligado") + ", App ativo: " + (appAtivo.isEmpty() ? "Nenhum" : appAtivo));
    }
}
