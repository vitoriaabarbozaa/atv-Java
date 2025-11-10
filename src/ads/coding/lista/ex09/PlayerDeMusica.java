package ads.coding.lista.ex09;

public class PlayerDeMusica {
	public enum Status { PARADO, TOCANDO, PAUSADO }

    private String faixaAtual;
    private Status status;

    public PlayerDeMusica() {
        this.faixaAtual = "";
        this.status = Status.PARADO;
    }

    public void tocar(String faixa) {
        this.faixaAtual = faixa;
        this.status = Status.TOCANDO;
        System.out.println("Tocando: " + faixaAtual);
    }

    public void pausar() {
        if (status == Status.TOCANDO) {
            status = Status.PAUSADO;
            System.out.println("Pausado: " + faixaAtual);
        }
    }

    public void parar() {
        status = Status.PARADO;
        System.out.println("Parado.");
    }

    public String getFaixaAtual() {
        return faixaAtual;
    }

    public Status getStatus() {
        return status;
    }
}
