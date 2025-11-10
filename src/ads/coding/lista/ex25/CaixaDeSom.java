package ads.coding.lista.ex25;

public class CaixaDeSom {

    private boolean ligada = false;
    private int volume = 5;
    private boolean mudo = false;

    public void ligar() {
        ligada = true;
        System.out.println("Caixa ligada.");
    }

    public void desligar() {
        ligada = false;
        System.out.println("Caixa desligada.");
    }

    public void setVolume(int v) {
        volume = v;
        System.out.println("Volume ajustado para " + volume);
    }

    public void ativarMudo() {
        mudo = true;
        System.out.println("Mudo ativado.");
    }

    public void desativarMudo() {
        mudo = false;
        System.out.println("Mudo desativado.");
    }

    public void status() {
        System.out.println("Caixa: " + (ligada ? "Ligada" : "Desligada") + ", Volume: " + (mudo ? 0 : volume) + (mudo ? " (mudo)" : ""));
    }
}
