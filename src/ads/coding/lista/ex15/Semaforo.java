package ads.coding.lista.ex15;

public class Semaforo {
	public enum Cor { VERMELHO, VERDE, AMARELO }

    private Cor corAtual;

    public Semaforo() {
        this.corAtual = Cor.VERMELHO;
    }

    public void avancar() {
        switch (corAtual) {
            case VERMELHO: corAtual = Cor.VERDE; break;
            case VERDE: corAtual = Cor.AMARELO; break;
            case AMARELO: corAtual = Cor.VERMELHO; break;
        }
        System.out.println("Semáforo agora: " + corAtual);
    }

    public Cor getCorAtual() {
        return corAtual;
    }
}
