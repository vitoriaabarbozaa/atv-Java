package ads.coding.lista.ex10;

public class ElevadorPredial {
	private int andarAtual;
    private int andarMin;
    private int andarMax;

    public ElevadorPredial(int andarMin, int andarMax) {
        this.andarMin = andarMin;
        this.andarMax = andarMax;
        this.andarAtual = andarMin;
    }

    public void subir() {
        if (andarAtual < andarMax) {
            andarAtual++;
            System.out.println("Subiu para o andar " + andarAtual);
        } else {
            System.out.println("Já está no topo (andar " + andarMax + ").");
        }
    }

    public void descer() {
        if (andarAtual > andarMin) {
            andarAtual--;
            System.out.println("Desceu para o andar " + andarAtual);
        } else {
            System.out.println("Já está no térreo/limite mínimo (andar " + andarMin + ").");
        }
    }

    public int getAndarAtual() {
        return andarAtual;
    }

    public int getAndarMax() {
        return andarMax;
    }
}
