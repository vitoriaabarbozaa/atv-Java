package ads.coding.lista.ex20;

public class Liquidificador {
	
    private boolean ligado = false;
    private int velocidade = 0;

    public void ligar() {
        ligado = true;
        System.out.println("Liquidificador ligado.");
    }

    public void desligar() {
        ligado = false;
        System.out.println("Liquidificador desligado.");
    }

    public void setVelocidade(int v) {
        velocidade = v;
        System.out.println("Velocidade ajustada para " + velocidade);
    }

    public void bater() {
        if (ligado) {
            System.out.println("Batendo no liquidificador na velocidade " + velocidade);
        } else {
            System.out.println("Não é possível bater. O liquidificador está desligado!");
        }
    }
}
