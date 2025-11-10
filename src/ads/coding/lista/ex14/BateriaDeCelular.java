package ads.coding.lista.ex14;

public class BateriaDeCelular {
	private int nivel; // 0-100

    public BateriaDeCelular(int nivelInicial) {
        this.nivel = Math.max(0, Math.min(100, nivelInicial));
    }

    public void consumir(int percent) {
        nivel = Math.max(0, nivel - Math.abs(percent));
        System.out.println("Consumo: -" + percent + "% -> nível: " + nivel + "%");
    }

    public void carregar(int percent) {
        nivel = Math.min(100, nivel + Math.abs(percent));
        System.out.println("Carregando: +" + percent + "% -> nível: " + nivel + "%");
    }

    public int getNivel() {
        return nivel;
    }

    public boolean estaVazia() {
        return nivel == 0;
    }
}
